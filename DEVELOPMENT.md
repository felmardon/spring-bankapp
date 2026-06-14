# Development Guide

This guide provides instructions for developers who want to contribute to or modify the Spring BankApp project.

## Table of Contents

- [Local Setup](#local-setup)
- [Project Structure](#project-structure)
- [Development Workflow](#development-workflow)
- [Testing](#testing)
- [Coding Standards](#coding-standards)
- [Common Tasks](#common-tasks)
- [Debugging](#debugging)

## Local Setup

### Prerequisites

- **Java 17 or higher** - Check with `java -version`
- **Maven 3.8 or higher** - Check with `mvn --version`
- **Git** - Check with `git --version`
- **IDE** - IntelliJ IDEA, Eclipse, or VS Code with Spring extensions

### Initial Setup

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd spring-bankapp
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run tests**:
   ```bash
   mvn test
   ```

4. **Start the application**:
   ```bash
   mvn spring-boot:run -pl bankapp-web
   ```

5. **Verify it's running**:
   ```bash
   curl http://localhost:8080/api/accounts \
     -u admin:admin123
   ```

## Project Structure

### Module Dependencies

```
bankapp-reactive    bankapp-web
        \                /
         \              /
          \            /
           bankapp-core
                |
           bankapp-domain
```

### Module Descriptions

| Module | Purpose | Notable Components |
|--------|---------|-------------------|
| **bankapp-domain** | Domain layer (no Spring deps) | Entities, Exceptions, DTOs |
| **bankapp-core** | Business logic | Services, Repositories, Config, AOP |
| **bankapp-web** | REST API & Web | Controllers, Security, Interceptors |
| **bankapp-reactive** | Reactive alternative | WebFlux, MongoDB (separate app) |

## Development Workflow

### Adding a New Feature

#### Step 1: Identify the Layers

```
User Request
    ↓
REST Controller (bankapp-web)
    ↓
Service Interface & Implementation (bankapp-core)
    ↓
Repository (bankapp-core)
    ↓
Domain Entity (bankapp-domain)
    ↓
Database
```

#### Step 2: Start with Domain Layer

Create entities and exceptions in `bankapp-domain`:

```java
package com.bankapp.domain;

@Entity
@Table(name = "your_table")
public class YourEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @Column(name = "your_column")
    private String yourField;
    
    // constructors, getters, setters
}
```

#### Step 3: Create Repository

In `bankapp-core`:

```java
package com.bankapp.repository;

@Repository
public interface YourRepository extends JpaRepository<YourEntity, Long> {
    List<YourEntity> findByYourField(String yourField);
}
```

#### Step 4: Implement Service

In `bankapp-core`:

```java
package com.bankapp.service;

public interface YourService {
    YourEntity create(YourEntity entity);
    Optional<YourEntity> findById(Long id);
}

@Service
@Transactional
public class YourServiceImpl implements YourService {
    private final YourRepository repository;
    
    public YourServiceImpl(YourRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public YourEntity create(YourEntity entity) {
        return repository.save(entity);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<YourEntity> findById(Long id) {
        return repository.findById(id);
    }
}
```

#### Step 5: Write Tests

In `bankapp-core/src/test/java/com/bankapp/service/`:

```java
@ExtendWith(MockitoExtension.class)
class YourServiceImplTest {
    
    @Mock
    private YourRepository repository;
    
    @InjectMocks
    private YourServiceImpl service;
    
    @Test
    void testCreate() {
        YourEntity entity = new YourEntity();
        when(repository.save(any())).thenReturn(entity);
        
        YourEntity result = service.create(entity);
        
        assertNotNull(result);
        verify(repository, times(1)).save(any());
    }
}
```

#### Step 6: Create REST Controller

In `bankapp-web`:

```java
package com.bankapp.controller;

@RestController
@RequestMapping("/api/your-resource")
public class YourRestController {
    
    private final YourService service;
    
    public YourRestController(YourService service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<YourEntity>> getAll() {
        // implementation
    }
    
    @PostMapping
    public ResponseEntity<YourEntity> create(@Valid @RequestBody YourRequest request) {
        // implementation
    }
}
```

#### Step 7: Update Security Config

In `bankapp-web/src/main/java/com/bankapp/security/SecurityConfig.java`:

```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers(HttpMethod.GET, "/api/your-resource/**")
        .hasAnyRole("CUSTOMER", "ADMIN")
    .requestMatchers(HttpMethod.POST, "/api/your-resource/**")
        .hasRole("ADMIN")
    // ... other rules
)
```

#### Step 8: Update API Documentation

Update `API.md` with new endpoint documentation.

### Running Specific Modules

```bash
# Run just the core module tests
mvn test -pl bankapp-core

# Run just the web module
mvn spring-boot:run -pl bankapp-web

# Run only integration tests
mvn test -pl bankapp-web -Dgroups=integration

# Build without tests
mvn install -DskipTests
```

## Testing

### Unit Tests

Located in `src/test/java/` with `.java.Test` suffix.

```bash
mvn test -pl bankapp-core
```

### Integration Tests

Marked with `@SpringBootTest` annotation.

```bash
mvn verify -pl bankapp-web
```

### Test Coverage

Run with coverage report:
```bash
mvn test jacoco:report
```

Access report at: `target/site/jacoco/index.html`

### Writing Tests

**Best Practices**:

1. **One assertion per test method** (or closely related assertions)
2. **Arrange-Act-Assert pattern**:
   ```java
   @Test
   void testSomething() {
       // Arrange
       UserEntity user = new UserEntity("John");
       
       // Act
       userService.createUser(user);
       
       // Assert
       assertEquals("John", user.getName());
   }
   ```

3. **Mock external dependencies**:
   ```java
   @Mock
   private ExternalService externalService;
   
   @Test
   void testWithMock() {
       when(externalService.call()).thenReturn(expectedValue);
       // test
   }
   ```

4. **Use descriptive test names**:
   ```java
   // Good
   void shouldThrowExceptionWhenAmountIsNegative()
   
   // Bad
   void testValidation()
   ```

## Coding Standards

### Code Style

1. **Naming Conventions**:
   - Classes: `PascalCase` (e.g., `BankAccountService`)
   - Methods: `camelCase` (e.g., `createBankAccount`)
   - Constants: `UPPER_SNAKE_CASE` (e.g., `MAX_AMOUNT`)
   - Packages: `lowercase` (e.g., `com.bankapp.service`)

2. **Code Organization**:
   ```java
   public class MyClass {
       // 1. Constants
       private static final Logger log = ...;
       
       // 2. Static variables
       private static String staticField;
       
       // 3. Instance variables
       private String instanceField;
       
       // 4. Constructors
       public MyClass() { }
       
       // 5. Public methods
       public void publicMethod() { }
       
       // 6. Protected methods
       protected void protectedMethod() { }
       
       // 7. Private methods
       private void privateMethod() { }
   }
   ```

3. **Javadoc**:
   ```java
   /**
    * Creates a new bank account with the specified initial balance.
    *
    * @param initialBalance the initial balance for the account
    * @return the created BankAccountDetails entity
    * @throws IllegalArgumentException if balance is negative
    */
   public BankAccountDetails createAccount(int initialBalance) {
       // implementation
   }
   ```

4. **Comments**:
   - Use comments to explain **why**, not **what**
   - Keep comments up-to-date with code changes

5. **Line Length**: Maximum 100 characters (except URLs)

### Spring Best Practices

1. **Use Constructor Injection**:
   ```java
   // Good
   @Service
   public class MyService {
       private final MyRepository repository;
       
       public MyService(MyRepository repository) {
           this.repository = repository;
       }
   }
   
   // Avoid
   @Service
   public class MyService {
       @Autowired
       private MyRepository repository;
   }
   ```

2. **Use @Transactional Wisely**:
   ```java
   @Service
   @Transactional  // For write operations
   public class MyService {
       
       @Transactional(readOnly = true)  // For read operations
       public MyEntity findById(Long id) {
           return repository.findById(id);
       }
   }
   ```

3. **Exception Handling**:
   ```java
   @ExceptionHandler(NotFoundException.class)
   public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException ex) {
       return ResponseEntity.status(HttpStatus.NOT_FOUND)
           .body(new ErrorResponse(404, "Not Found", ex.getMessage()));
   }
   ```

## Common Tasks

### Add a New Dependency

Edit the appropriate `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-new-feature</artifactId>
    <version>2.0.0</version>
</dependency>
```

Then run: `mvn clean install`

### Add a New Configuration Class

```java
package com.bankapp.config;

@Configuration
public class MyConfig {
    
    @Bean
    public MyBean myBean() {
        return new MyBean();
    }
}
```

The `@Configuration` class should be in a package that Spring scans (under `com.bankapp`).

### Add Caching to a Method

```java
@Cacheable(value = "myCache", key = "#id")
public MyEntity findById(Long id) {
    return repository.findById(id);
}

@CacheEvict(value = "myCache", allEntries = true)
public void updateCache() {
    // triggers cache eviction
}
```

### Add Scheduled Task

```java
@Component
public class MyScheduledTask {
    
    @Scheduled(fixedRate = 60_000)  // Every 60 seconds
    public void runTask() {
        // task implementation
    }
}
```

### Add AOP Aspect

```java
@Aspect
@Component
public class MyAspect {
    
    @Before("execution(* com.bankapp.service.*.*(..))")
    public void beforeServiceCall(JoinPoint jp) {
        // before logic
    }
}
```

## Debugging

### Enable Debug Logging

In `application.yml`:
```yaml
logging:
  level:
    com.bankapp: DEBUG
    org.springframework: DEBUG
```

### Debug with IDE

**IntelliJ IDEA**:
1. Click line number to add breakpoint
2. Run → Debug
3. Use Debug toolbar to step through code

**VS Code**:
1. Install Debugger for Java extension
2. Click line number to add breakpoint
3. F5 to start debugging

### Remote Debugging

```bash
mvn spring-boot:run \
  -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=5005"
```

Then attach debugger to `localhost:5005`.

### Useful Debug Commands

```bash
# Show active beans
mvn spring-boot:run -Dspring-boot.run.arguments="--logging.level.org.springframework=DEBUG"

# Show SQL queries
SET spring.jpa.show-sql=true

# Show Hibernate statistics
spring.jpa.properties.hibernate.generate_statistics=true
```

### Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| Port 8080 in use | Change in `application.yml`: `server.port: 8090` |
| Tests fail with "No autowired" | Ensure `@SpringBootTest` or `@WebMvcTest` is present |
| Changes not reflected | Do `mvn clean install` and restart application |
| Database locked | Delete `target/` directory and rebuild |

---

**Version**: 1.0  
**Last Updated**: June 2026

