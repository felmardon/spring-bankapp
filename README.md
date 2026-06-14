# Spring BankApp

A comprehensive Spring Framework and Spring Boot educational project showcasing modern banking application architecture. This project consolidates concepts from the book **"Getting Started with Spring Framework, 4th Edition"** into a unified, modern Spring Boot 3 application with clean architecture and best practices.

## 📖 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Features](#features)
- [Getting Started](#getting-started)
- [Building and Running](#building-and-running)
- [API Documentation](#api-documentation)
- [Testing](#testing)
- [Configuration](#configuration)
- [Technology Stack](#technology-stack)
- [Contributing](#contributing)

## 🎯 Overview

Spring BankApp is a multi-module Spring Boot 3 application that demonstrates:
- Clean, layered architecture with separation of concerns
- Spring Data JPA with Hibernate ORM
- Spring Security with role-based access control
- Aspect-Oriented Programming (AOP)
- Caching with Spring Cache abstraction
- Scheduled tasks and async processing
- Event-driven architecture with Spring events
- Reactive programming with WebFlux and MongoDB (separate module)
- Comprehensive testing with JUnit 5 and Mockito

## 🏗️ Architecture

The project follows a multi-module Maven structure:

```
spring-bankapp/
├── bankapp-domain/       # Domain entities, DTOs, exceptions (no Spring deps)
├── bankapp-core/         # Services, repositories, configuration, AOP, events
├── bankapp-web/          # REST controllers, security, web config (MVC)
├── bankapp-reactive/     # Reactive controllers, WebFlux, MongoDB (separate app)
└── pom.xml              # Parent POM with dependency management
```

### Module Responsibilities

| Module | Purpose | Key Components |
|--------|---------|-----------------|
| **bankapp-domain** | Core business logic | BankAccountDetails, FixedDepositDetails, Exceptions |
| **bankapp-core** | Business services | Services, Repositories, JPA config, AOP, Events, Caching |
| **bankapp-web** | REST API & UI | Controllers, Security, Interceptors, DTOs |
| **bankapp-reactive** | Reactive alternative | WebFlux, MongoDB, Reactive services |

## ✨ Features

### Bank Account Management
- Create and manage customer bank accounts
- View account details and balance
- Real-time transaction logging

### Fixed Deposit Management
- Create and edit fixed deposit accounts
- Automatic balance deduction when deposits are created
- Query deposits by various criteria (tenure, amount, account)
- Soft delete capability (mark inactive)
- Event notifications on deposit creation

### Security
- Role-based access control (ADMIN, CUSTOMER)
- HTTP Basic authentication for REST API
- Stateless API design
- Method-level security with @PreAuthorize

### Infrastructure
- **Caching**: In-memory cache for fixed deposit listings
- **Scheduling**: Periodic job to process inactive deposits
- **AOP**: Logging and performance monitoring
- **Events**: Application-level event system for domain events
- **Validation**: Bean Validation on all DTOs and entities

### Data Management
- H2 embedded database (development)
- Hibernate auto-schema creation
- Data initialization on startup

## 🚀 Getting Started

### Prerequisites

- **Java 17+** (required)
- **Maven 3.8+** (required)
- **MongoDB** (optional, only for reactive module)

### Installation

```bash
# Clone the repository
git clone <repository-url>
cd spring-bankapp

# Build the project
mvn clean install

# Run all tests
mvn clean test
```

### Quick Start (Web Module)

```bash
# Run the main Spring Boot application
mvn spring-boot:run -pl bankapp-web

# The application will start on http://localhost:8080
```

### Quick Start (Reactive Module)

```bash
# Ensure MongoDB is running on localhost:27017
# Then run the reactive application
mvn spring-boot:run -pl bankapp-reactive

# The application will start on http://localhost:8081
```

## 🔨 Building and Running

### Build

```bash
# Full build with tests
mvn clean install

# Build skip tests
mvn clean install -DskipTests

# Build specific module
mvn clean install -pl bankapp-core
```

### Run Individual Applications

**MVC Application (port 8080)**:
```bash
mvn spring-boot:run -pl bankapp-web
```

**Reactive Application (port 8081)**:
```bash
mvn spring-boot:run -pl bankapp-reactive
```

### Database Access

Once the app is running, access the H2 Console:
```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:bankappdb
Username: sa
Password: (leave empty)
```

## 📚 API Documentation

### Authentication

All REST endpoints require HTTP Basic authentication. Use one of the default credentials:

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| customer1 | cust123 | CUSTOMER |
| customer2 | cust123 | CUSTOMER |

### Base URL

```
http://localhost:8080/api
```

### Bank Accounts API

#### List All Accounts
```http
GET /api/accounts
Authorization: Basic admin:admin123
```

**Response (200 OK)**:
```json
[
  {
    "accountId": 1,
    "balanceAmount": 100000,
    "lastTransactionTimestamp": "2026-06-14T10:30:00"
  }
]
```

#### Get Account by ID
```http
GET /api/accounts/{id}
Authorization: Basic admin:admin123
```

**Response (200 OK)**:
```json
{
  "accountId": 1,
  "balanceAmount": 100000,
  "lastTransactionTimestamp": "2026-06-14T10:30:00"
}
```

#### Create New Account
```http
POST /api/accounts
Authorization: Basic admin:admin123
Content-Type: application/json

{
  "initialBalance": 50000
}
```

**Response (201 Created)**:
```json
{
  "accountId": 3,
  "balanceAmount": 50000,
  "lastTransactionTimestamp": "2026-06-14T11:00:00"
}
```

### Fixed Deposits API

#### List All Fixed Deposits
```http
GET /api/fixed-deposits
Authorization: Basic customer1:cust123
```

**Response (200 OK)**:
```json
[
  {
    "fixedDepositId": 1,
    "fdAmount": 10000,
    "tenure": 12,
    "email": "alice@example.com",
    "active": "Y",
    "fdCreationDate": "2026-03-14"
  }
]
```

#### Get Fixed Deposit by ID
```http
GET /api/fixed-deposits/{id}
Authorization: Basic customer1:cust123
```

#### Create Fixed Deposit
```http
POST /api/fixed-deposits
Authorization: Basic customer1:cust123
Content-Type: application/json

{
  "accountId": 1,
  "amount": 25000,
  "tenure": 24,
  "email": "customer@example.com"
}
```

**Validation Rules**:
- `amount`: 1,000 - 500,000
- `tenure`: Minimum 6 months
- `email`: Valid email format

**Response (201 Created)**:
```json
{
  "fixedDepositId": 2,
  "fdAmount": 25000,
  "tenure": 24,
  "email": "customer@example.com",
  "active": "Y",
  "fdCreationDate": "2026-06-14"
}
```

#### Update Fixed Deposit
```http
PUT /api/fixed-deposits/{id}
Authorization: Basic customer1:cust123
Content-Type: application/json

{
  "accountId": 1,
  "amount": 30000,
  "tenure": 24,
  "email": "updated@example.com"
}
```

**Response (200 OK)**:
```json
{
  "fixedDepositId": 2,
  "fdAmount": 30000,
  "tenure": 24,
  "email": "updated@example.com",
  "active": "Y"
}
```

#### Close (Soft Delete) Fixed Deposit
```http
DELETE /api/fixed-deposits/{id}
Authorization: Basic customer1:cust123
```

**Response (204 No Content)**:
(No body)

#### Find Deposits by Account
```http
GET /api/fixed-deposits/by-account/{accountId}
Authorization: Basic customer1:cust123
```

#### Find Deposits by Tenure
```http
GET /api/fixed-deposits/by-tenure/{tenure}
Authorization: Basic customer1:cust123
```

### Error Responses

All error responses follow this format:

```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "details": [
    "amount: Deposit amount must be at least 1000"
  ]
}
```

#### Common Status Codes

| Code | Scenario |
|------|----------|
| 200 | Success |
| 201 | Resource created |
| 204 | No content (successful delete) |
| 400 | Validation error or bad request |
| 404 | Resource not found |
| 409 | Conflict (e.g., insufficient balance) |
| 500 | Internal server error |

#### Specific Errors

**Insufficient Balance**:
```json
{
  "status": 409,
  "error": "Insufficient Balance",
  "message": "Account 1: requested 50000 but only 10000 available"
}
```

**Fixed Deposit Not Found**:
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "No fixed deposit found with id: 999"
}
```

## 🧪 Testing

### Run All Tests

```bash
mvn clean test
```

### Run Tests for Specific Module

```bash
mvn test -pl bankapp-core
mvn test -pl bankapp-web
```

### Test Coverage

The project includes 44+ tests:

- **Unit Tests**: Service logic, domain models, exceptions
- **Integration Tests**: Application context loading
- **Aspect Tests**: AOP functionality
- **Mock Tests**: Repository interactions

### Test Modules

- `bankapp-domain`: 16 tests
- `bankapp-core`: 21 tests
- `bankapp-web`: 7 tests

## ⚙️ Configuration

### Application Properties

Edit `bankapp-web/src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: spring-bankapp
  
  datasource:
    url: jdbc:h2:mem:bankappdb
    driver-class-name: org.h2.Driver
  
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
  
  h2:
    console:
      enabled: true

server:
  port: 8080

logging:
  level:
    com.bankapp: DEBUG
```

### Profiles

**Development** (default):
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

**Production**:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

## 💻 Technology Stack

### Core
- **Spring Boot 3.3.6**
- **Spring Framework 6.x**
- **Spring Data JPA**
- **Spring Security**
- **Spring AOP**

### Database
- **Hibernate ORM**
- **H2 Database** (development)
- **MongoDB** (reactive module)

### Testing
- **JUnit 5**
- **Mockito**
- **Spring Test Framework**

### Build & Packaging
- **Maven 3.8+**
- **Java 17**

## 📋 Project Structure

```
spring-bankapp/
├── README.md                    # This file
├── API.md                       # Detailed API documentation
├── pom.xml                      # Parent POM
│
├── bankapp-domain/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/bankapp/
│       │   ├── domain/              # JPA entities
│       │   └── exception/           # Custom exceptions
│       └── test/java/com/bankapp/
│
├── bankapp-core/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/bankapp/
│       │   ├── service/             # Business logic
│       │   ├── repository/          # Data access
│       │   ├── config/              # Spring configuration
│       │   ├── aspect/              # AOP aspects
│       │   ├── event/               # Domain events
│       │   └── job/                 # Scheduled tasks
│       └── test/java/com/bankapp/
│
├── bankapp-web/
│   ├── pom.xml
│   ├── src/main/resources/application.yml
│   └── src/
│       ├── main/java/com/bankapp/
│       │   ├── controller/          # REST controllers
│       │   ├── security/            # Security config
│       │   ├── config/              # Web config
│       │   ├── interceptor/         # HTTP interceptors
│       │   └── dto/                 # Request/Response DTOs
│       └── test/java/com/bankapp/
│
└── bankapp-reactive/
    ├── pom.xml
    ├── src/main/resources/application.yml
    └── src/
        └── main/java/com/bankapp/reactive/
            ├── controller/          # Reactive controllers
            ├── service/             # Reactive services
            ├── repository/          # MongoDB repositories
            ├── config/              # Reactive config
            └── domain/              # MongoDB documents
```

## 🛠️ Development Workflow

### Adding a New Feature

1. **Define Domain Model** in `bankapp-domain`
2. **Implement Service** in `bankapp-core`
3. **Create Repository** in `bankapp-core`
4. **Write Tests** in corresponding test package
5. **Create REST Endpoint** in `bankapp-web`
6. **Add Security Rules** in `bankapp-web` SecurityConfig

### Code Style

- Use meaningful variable and method names
- Add Javadoc for public classes and methods
- Follow Spring Framework conventions
- Use proper exception handling
- Keep methods focused and testable

## 🐛 Troubleshooting

### Port Already in Use
```bash
# Change port in application.yml
server:
  port: 8090
```

### MongoDB Connection Issues
Ensure MongoDB is running:
```bash
# macOS (if installed via Homebrew)
brew services start mongodb-community

# Or run with Docker
docker run -d -p 27017:27017 mongo
```

### Build Failures
```bash
# Clean and rebuild
mvn clean install -DskipTests

# Check Java version
java -version  # Should be 17+
```

## 📝 License

This project is provided as educational material for learning Spring Framework concepts.

## 📧 Support

For issues, questions, or suggestions, please refer to the API documentation in `API.md`.

---

**Last Updated**: June 2026  
**Java Version**: 17+  
**Spring Boot**: 3.3.6  
**Maven**: 3.8+
