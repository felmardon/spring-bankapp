# Quick Start Guide

Get the Spring BankApp running in 5 minutes.

## Prerequisites

- Java 17+
- Maven 3.8+

## 1. Clone & Build (1 minute)

```bash
# Clone repository
git clone <repository-url>
cd spring-bankapp

# Build project
mvn clean install
```

## 2. Start Application (30 seconds)

```bash
mvn spring-boot:run -pl bankapp-web
```

The application starts on **http://localhost:8080**

## 3. Verify It's Running (1 minute)

```bash
# In another terminal
curl -u admin:admin123 http://localhost:8080/api/accounts
```

You should get an empty list `[]` or existing accounts.

## 4. Create Your First Account (1 minute)

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "initialBalance": 100000
  }'
```

**Response**:
```json
{
  "accountId": 1,
  "balanceAmount": 100000,
  "lastTransactionTimestamp": "2026-06-14T10:05:00"
}
```

## 5. Create a Fixed Deposit (1 minute)

```bash
curl -X POST http://localhost:8080/api/fixed-deposits \
  -H "Content-Type: application/json" \
  -u customer1:cust123 \
  -d '{
    "accountId": 1,
    "amount": 25000,
    "tenure": 12,
    "email": "customer@example.com"
  }'
```

**Result**: Account balance is reduced from 100,000 to 75,000

## Default Credentials

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| customer1 | cust123 | CUSTOMER |
| customer2 | cust123 | CUSTOMER |

## Key Endpoints

### Accounts

```
GET    /api/accounts              # List all accounts
GET    /api/accounts/{id}         # Get account by ID
POST   /api/accounts              # Create account (ADMIN)
```

### Fixed Deposits

```
GET    /api/fixed-deposits                    # List all deposits
GET    /api/fixed-deposits/{id}              # Get deposit by ID
POST   /api/fixed-deposits                   # Create deposit
PUT    /api/fixed-deposits/{id}              # Update deposit
DELETE /api/fixed-deposits/{id}              # Close deposit (ADMIN)
GET    /api/fixed-deposits/by-account/{id}   # Find by account
GET    /api/fixed-deposits/by-tenure/{months}# Find by tenure
```

## Database Access

**H2 Console**: http://localhost:8080/h2-console

- **URL**: `jdbc:h2:mem:bankappdb`
- **Username**: `sa`
- **Password**: (empty)

## Run Tests

```bash
mvn test
```

Expected: **44+ tests pass**

## Development Commands

```bash
# Build without tests
mvn clean install -DskipTests

# Run specific module
mvn spring-boot:run -pl bankapp-core

# Run tests for module
mvn test -pl bankapp-core

# Debug mode
mvn spring-boot:run -pl bankapp-web -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

## Next Steps

1. **Read the full README**: See `README.md` for comprehensive overview
2. **Explore API**: Check `API.md` for detailed endpoint documentation
3. **Development Guide**: Review `DEVELOPMENT.md` for coding standards
4. **View Architecture**: Check `bankapp-web/src/main/java/com/bankapp/`

## Common Issues

### Port 8080 in Use

Edit `bankapp-web/src/main/resources/application.yml`:
```yaml
server:
  port: 8090
```

### Tests Fail

```bash
mvn clean install
```

### Database Issues

Delete and rebuild:
```bash
rm -rf target/
mvn clean install
```

## Try with Postman

1. Create new collection
2. Add variables: `base_url=http://localhost:8080`, `user=admin`, `pass=admin123`
3. Import these requests:

**Create Account**
```
POST {{base_url}}/api/accounts
Auth: Basic Auth
Username: {{user}}
Password: {{pass}}
Body (JSON):
{
  "initialBalance": 50000
}
```

**List Accounts**
```
GET {{base_url}}/api/accounts
Auth: Basic Auth
Username: {{user}}
Password: {{pass}}
```

## Architecture at a Glance

```
┌─────────────────────────────────────────┐
│        REST Controllers (port 8080)     │  bankapp-web
├─────────────────────────────────────────┤
│        Spring Security (HTTP Basic)     │
├─────────────────────────────────────────┤
│  Services / Business Logic              │  bankapp-core
│  Repositories / Data Access             │
│  Caching / AOP / Events / Tasks         │
├─────────────────────────────────────────┤
│  Domain Entities / Exceptions           │  bankapp-domain
├─────────────────────────────────────────┤
│        Hibernate ORM                    │
├─────────────────────────────────────────┤
│        H2 In-Memory Database            │
└─────────────────────────────────────────┘
```

## Reactive Alternative

The `bankapp-reactive` module provides WebFlux + MongoDB:

```bash
# Ensure MongoDB is running
docker run -d -p 27017:27017 mongo

# Start reactive app (runs on port 8081)
mvn spring-boot:run -pl bankapp-reactive
```

---

**That's it! You're ready to start development.** 🚀

For more details, see the full documentation:
- **README.md** - Complete project overview
- **API.md** - Detailed API reference
- **DEVELOPMENT.md** - Development guide & best practices

