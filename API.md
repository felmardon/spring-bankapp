# Spring BankApp - API Documentation

Complete REST API reference for the Spring BankApp application.

## Table of Contents

- [Overview](#overview)
- [Authentication](#authentication)
- [API Endpoints](#api-endpoints)
  - [Bank Accounts](#bank-accounts)
  - [Fixed Deposits](#fixed-deposits)
- [Request/Response Formats](#requestresponse-formats)
- [Error Handling](#error-handling)
- [Rate Limiting](#rate-limiting)
- [Examples](#examples)

## Overview

The Spring BankApp REST API provides endpoints for managing bank accounts and fixed deposits. The API uses HTTP status codes to indicate success or failure and returns JSON-formatted responses.

### Base URL

```
http://localhost:8080/api
```

### API Version

Currently on **v1.0** (implicit in base URL)

### Content Negotiation

- **Request**: `Content-Type: application/json`
- **Response**: `Content-Type: application/json`

## Authentication

### Method: HTTP Basic Authentication

All API endpoints require HTTP Basic Authentication. The client must include the `Authorization` header with base64-encoded credentials.

### Default Users

| Username | Password | Role | Access Level |
|----------|----------|------|--------------|
| admin | admin123 | ADMIN | Full access |
| customer1 | cust123 | CUSTOMER | Limited access |
| customer2 | cust123 | CUSTOMER | Limited access |

### Authentication Header Format

```http
Authorization: Basic {base64(username:password)}
```

**Example**:
```bash
# For user 'admin' with password 'admin123'
curl -H "Authorization: Basic YWRtaW46YWRtaW4xMjM=" http://localhost:8080/api/accounts

# Using curl's -u flag (automatic base64 encoding)
curl -u admin:admin123 http://localhost:8080/api/accounts
```

### Roles and Permissions

| Endpoint | GET | POST | PUT | DELETE |
|----------|-----|------|-----|--------|
| `/accounts` | CUSTOMER, ADMIN | ADMIN | ADMIN | ADMIN |
| `/fixed-deposits` | CUSTOMER, ADMIN | CUSTOMER, ADMIN | CUSTOMER, ADMIN | ADMIN |

---

## API Endpoints

### Bank Accounts

Endpoints for managing customer bank accounts.

#### List All Accounts

**Endpoint**: `GET /api/accounts`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Retrieve all bank accounts in the system.

**Request**:
```http
GET /api/accounts HTTP/1.1
Host: localhost:8080
Authorization: Basic YWRtaW46YWRtaW4xMjM=
```

**Response** (200 OK):
```json
[
  {
    "accountId": 1,
    "balanceAmount": 90000,
    "lastTransactionTimestamp": "2026-06-14T15:30:00",
    "fixedDeposits": []
  },
  {
    "accountId": 2,
    "balanceAmount": 50000,
    "lastTransactionTimestamp": "2026-06-14T14:20:00",
    "fixedDeposits": []
  }
]
```

**Possible Status Codes**:
- `200 OK` - Successfully retrieved accounts
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Insufficient permissions

---

#### Get Account by ID

**Endpoint**: `GET /api/accounts/{id}`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Retrieve details of a specific bank account.

**Path Parameters**:
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `id` | Long | Yes | Account ID |

**Request**:
```http
GET /api/accounts/1 HTTP/1.1
Host: localhost:8080
Authorization: Basic YWRtaW46YWRtaW4xMjM=
```

**Response** (200 OK):
```json
{
  "accountId": 1,
  "balanceAmount": 90000,
  "lastTransactionTimestamp": "2026-06-14T15:30:00",
  "fixedDeposits": [
    {
      "fixedDepositId": 1,
      "fdAmount": 10000,
      "tenure": 12,
      "email": "alice@example.com",
      "active": "Y"
    }
  ]
}
```

**Possible Status Codes**:
- `200 OK` - Successfully retrieved account
- `400 Bad Request` - Invalid account ID format
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Insufficient permissions

---

#### Create Account

**Endpoint**: `POST /api/accounts`

**Authentication**: Required (ADMIN only)

**Description**: Create a new bank account with an initial balance.

**Request Body**:
```json
{
  "initialBalance": 50000
}
```

**Field Validation**:
| Field | Type | Min | Max | Required | Notes |
|-------|------|-----|-----|----------|-------|
| `initialBalance` | Integer | 0 | - | Yes | Cannot be negative |

**Request**:
```http
POST /api/accounts HTTP/1.1
Host: localhost:8080
Authorization: Basic YWRtaW46YWRtaW4xMjM=
Content-Type: application/json
Content-Length: 30

{
  "initialBalance": 50000
}
```

**Response** (201 Created):
```json
{
  "accountId": 3,
  "balanceAmount": 50000,
  "lastTransactionTimestamp": "2026-06-14T16:00:00",
  "fixedDeposits": []
}
```

**Possible Status Codes**:
- `201 Created` - Account successfully created
- `400 Bad Request` - Validation error (negative balance, etc.)
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Only ADMIN can create accounts

---

### Fixed Deposits

Endpoints for managing fixed deposit accounts.

#### List All Fixed Deposits

**Endpoint**: `GET /api/fixed-deposits`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Retrieve all fixed deposits.

**Query Parameters**:
None (additional filtering available via dedicated endpoints)

**Request**:
```http
GET /api/fixed-deposits HTTP/1.1
Host: localhost:8080
Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=
```

**Response** (200 OK):
```json
[
  {
    "fixedDepositId": 1,
    "fdAmount": 10000,
    "tenure": 12,
    "email": "alice@example.com",
    "active": "Y",
    "fdCreationDate": "2026-03-14",
    "maturityDate": null,
    "bankAccount": {
      "accountId": 1,
      "balanceAmount": 90000
    }
  },
  {
    "fixedDepositId": 2,
    "fdAmount": 25000,
    "tenure": 24,
    "email": "alice@example.com",
    "active": "Y",
    "fdCreationDate": "2026-05-14",
    "maturityDate": null,
    "bankAccount": {
      "accountId": 1,
      "balanceAmount": 90000
    }
  }
]
```

**Possible Status Codes**:
- `200 OK` - Successfully retrieved deposits
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Insufficient permissions

---

#### Get Fixed Deposit by ID

**Endpoint**: `GET /api/fixed-deposits/{id}`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Retrieve details of a specific fixed deposit.

**Path Parameters**:
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `id` | Long | Yes | Fixed Deposit ID |

**Request**:
```http
GET /api/fixed-deposits/1 HTTP/1.1
Host: localhost:8080
Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=
```

**Response** (200 OK):
```json
{
  "fixedDepositId": 1,
  "fdAmount": 10000,
  "tenure": 12,
  "email": "alice@example.com",
  "active": "Y",
  "fdCreationDate": "2026-03-14",
  "maturityDate": null,
  "bankAccount": {
    "accountId": 1,
    "balanceAmount": 90000
  }
}
```

**Possible Status Codes**:
- `200 OK` - Successfully retrieved deposit
- `404 Not Found` - Deposit ID not found
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Insufficient permissions

---

#### Create Fixed Deposit

**Endpoint**: `POST /api/fixed-deposits`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Create a new fixed deposit. The deposit amount is automatically deducted from the specified account's balance.

**Request Body**:
```json
{
  "accountId": 1,
  "amount": 25000,
  "tenure": 24,
  "email": "customer@example.com"
}
```

**Field Validation**:
| Field | Type | Min | Max | Required | Notes |
|-------|------|-----|-----|----------|-------|
| `accountId` | Long | - | - | Yes | Account must exist |
| `amount` | Integer | 1000 | 500000 | Yes | Deposit amount |
| `tenure` | Integer | 6 | - | Yes | Months (minimum 6) |
| `email` | String | 5 | 100 | Yes | Valid email format |

**Business Rules**:
- Account must have sufficient balance to cover the deposit amount
- Amount must be between 1,000 and 500,000
- Tenure must be at least 6 months
- Email must be valid format

**Request**:
```http
POST /api/fixed-deposits HTTP/1.1
Host: localhost:8080
Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=
Content-Type: application/json
Content-Length: 80

{
  "accountId": 1,
  "amount": 25000,
  "tenure": 24,
  "email": "customer@example.com"
}
```

**Response** (201 Created):
```json
{
  "fixedDepositId": 3,
  "fdAmount": 25000,
  "tenure": 24,
  "email": "customer@example.com",
  "active": "Y",
  "fdCreationDate": "2026-06-14",
  "maturityDate": null,
  "bankAccount": {
    "accountId": 1,
    "balanceAmount": 65000
  }
}
```

**Side Effects**:
- Bank account balance is reduced by deposit amount
- Event `FixedDepositCreatedEvent` is published
- Cache entries for fixed deposits are invalidated

**Possible Status Codes**:
- `201 Created` - Deposit successfully created
- `400 Bad Request` - Validation error
- `409 Conflict` - Insufficient balance in account
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - CUSTOMER cannot access other accounts

---

#### Update Fixed Deposit

**Endpoint**: `PUT /api/fixed-deposits/{id}`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Update an existing fixed deposit. Only editable fields are `amount`, `tenure`, and `email`.

**Path Parameters**:
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `id` | Long | Yes | Fixed Deposit ID |

**Request Body**:
```json
{
  "accountId": 1,
  "amount": 30000,
  "tenure": 24,
  "email": "updated@example.com"
}
```

**Field Validation**: Same as Create endpoint

**Request**:
```http
PUT /api/fixed-deposits/1 HTTP/1.1
Host: localhost:8080
Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=
Content-Type: application/json
Content-Length: 80

{
  "accountId": 1,
  "amount": 30000,
  "tenure": 24,
  "email": "updated@example.com"
}
```

**Response** (200 OK):
```json
{
  "fixedDepositId": 1,
  "fdAmount": 30000,
  "tenure": 24,
  "email": "updated@example.com",
  "active": "Y",
  "fdCreationDate": "2026-03-14",
  "maturityDate": null,
  "bankAccount": {
    "accountId": 1,
    "balanceAmount": 60000
  }
}
```

**Side Effects**:
- Cache entries are invalidated

**Possible Status Codes**:
- `200 OK` - Deposit successfully updated
- `400 Bad Request` - Validation error
- `404 Not Found` - Deposit ID not found
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Insufficient permissions

---

#### Close Fixed Deposit (Soft Delete)

**Endpoint**: `DELETE /api/fixed-deposits/{id}`

**Authentication**: Required (ADMIN only)

**Description**: Close a fixed deposit by marking it as inactive. This is a soft delete operation.

**Path Parameters**:
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `id` | Long | Yes | Fixed Deposit ID |

**Request**:
```http
DELETE /api/fixed-deposits/1 HTTP/1.1
Host: localhost:8080
Authorization: Basic YWRtaW46YWRtaW4xMjM=
```

**Response** (204 No Content):
```
(empty body)
```

**Side Effects**:
- Fixed deposit is marked as inactive (`active = 'N'`)
- Cache entries are invalidated
- Scheduled job will send notification email

**Possible Status Codes**:
- `204 No Content` - Deposit successfully closed
- `404 Not Found` - Deposit ID not found
- `401 Unauthorized` - Invalid credentials
- `403 Forbidden` - Only ADMIN can delete

---

#### Find Deposits by Account

**Endpoint**: `GET /api/fixed-deposits/by-account/{accountId}`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Get all fixed deposits associated with a specific bank account.

**Path Parameters**:
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `accountId` | Long | Yes | Bank Account ID |

**Request**:
```http
GET /api/fixed-deposits/by-account/1 HTTP/1.1
Host: localhost:8080
Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=
```

**Response** (200 OK):
```json
[
  {
    "fixedDepositId": 1,
    "fdAmount": 10000,
    "tenure": 12,
    "email": "alice@example.com",
    "active": "Y",
    "fdCreationDate": "2026-03-14"
  },
  {
    "fixedDepositId": 2,
    "fdAmount": 25000,
    "tenure": 24,
    "email": "alice@example.com",
    "active": "Y",
    "fdCreationDate": "2026-05-14"
  }
]
```

**Possible Status Codes**:
- `200 OK` - Successfully retrieved deposits
- `400 Bad Request` - Invalid account ID
- `401 Unauthorized` - Invalid credentials

---

#### Find Deposits by Tenure

**Endpoint**: `GET /api/fixed-deposits/by-tenure/{tenure}`

**Authentication**: Required (CUSTOMER, ADMIN)

**Description**: Get all fixed deposits with a specific tenure period.

**Path Parameters**:
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `tenure` | Integer | Yes | Tenure in months |

**Request**:
```http
GET /api/fixed-deposits/by-tenure/12 HTTP/1.1
Host: localhost:8080
Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=
```

**Response** (200 OK):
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

**Possible Status Codes**:
- `200 OK` - Successfully retrieved deposits
- `400 Bad Request` - Invalid tenure value
- `401 Unauthorized` - Invalid credentials

---

## Request/Response Formats

### Standard Request Headers

```http
Content-Type: application/json
Accept: application/json
Authorization: Basic {base64_credentials}
```

### Timestamp Format

All timestamps use ISO 8601 format:
```
2026-06-14T15:30:00
```

### Date Format

All dates use ISO 8601 format:
```
2026-06-14
```

---

## Error Handling

### Standard Error Response Format

```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "details": [
    "amount: Deposit amount must be at least 1000",
    "tenure: Tenure must be at least 6 months"
  ]
}
```

### HTTP Status Codes

| Code | Name | Description |
|------|------|-------------|
| 200 | OK | Request succeeded |
| 201 | Created | Resource successfully created |
| 204 | No Content | Request succeeded with no content response |
| 400 | Bad Request | Invalid request syntax or validation error |
| 401 | Unauthorized | Authentication required or failed |
| 403 | Forbidden | Authenticated but not authorized to access |
| 404 | Not Found | Resource does not exist |
| 409 | Conflict | Request conflicts with current state (e.g., insufficient balance) |
| 500 | Internal Server Error | Server encountered unexpected condition |

### Specific Error Scenarios

#### Validation Error (400)

**Scenario**: Attempting to create deposit with invalid amount

**Response**:
```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "details": [
    "amount: Deposit amount must be at least 1000",
    "tenure: Tenure must be at least 6 months",
    "email: Must be a valid email address"
  ]
}
```

#### Insufficient Balance (409)

**Scenario**: Account has insufficient funds for deposit

**Response**:
```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 409,
  "error": "Insufficient Balance",
  "message": "Account 1: requested 50000 but only 10000 available"
}
```

#### Resource Not Found (404)

**Scenario**: Fixed deposit ID does not exist

**Response**:
```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "No fixed deposit found with id: 999"
}
```

#### Authentication Failure (401)

**Scenario**: Invalid credentials or missing authentication header

**Response**:
```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required to access this resource"
}
```

#### Authorization Failure (403)

**Scenario**: User lacks required permissions

**Response**:
```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied"
}
```

---

## Rate Limiting

Currently, there is no rate limiting implemented. All authenticated requests are processed immediately.

---

## Examples

### Complete Workflow Example

#### 1. Create a New Account

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -H "Authorization: Basic YWRtaW46YWRtaW4xMjM=" \
  -d '{
    "initialBalance": 100000
  }'
```

**Response**:
```json
{
  "accountId": 3,
  "balanceAmount": 100000,
  "lastTransactionTimestamp": "2026-06-14T16:00:00"
}
```

#### 2. Create a Fixed Deposit

```bash
curl -X POST http://localhost:8080/api/fixed-deposits \
  -H "Content-Type: application/json" \
  -H "Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=" \
  -d '{
    "accountId": 3,
    "amount": 50000,
    "tenure": 12,
    "email": "customer@example.com"
  }'
```

**Response**:
```json
{
  "fixedDepositId": 10,
  "fdAmount": 50000,
  "tenure": 12,
  "email": "customer@example.com",
  "active": "Y",
  "fdCreationDate": "2026-06-14",
  "bankAccount": {
    "accountId": 3,
    "balanceAmount": 50000
  }
}
```

Note: Account balance now shows 50,000 (100,000 - 50,000 = 50,000)

#### 3. Get All Deposits for Account

```bash
curl http://localhost:8080/api/fixed-deposits/by-account/3 \
  -H "Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM="
```

#### 4. Update the Deposit

```bash
curl -X PUT http://localhost:8080/api/fixed-deposits/10 \
  -H "Content-Type: application/json" \
  -H "Authorization: Basic Y3VzdG9tZXIxOmN1c3QxMjM=" \
  -d '{
    "accountId": 3,
    "amount": 55000,
    "tenure": 24,
    "email": "updated@example.com"
  }'
```

#### 5. Close the Deposit

```bash
curl -X DELETE http://localhost:8080/api/fixed-deposits/10 \
  -H "Authorization: Basic YWRtaW46YWRtaW4xMjM="
```

---

## Integration Testing with cURL

### Save Credentials

Create `.curlrc` file in your home directory:
```
--user admin:admin123
--header "Content-Type: application/json"
```

### Quick Commands

```bash
# List accounts
curl http://localhost:8080/api/accounts

# Get specific account
curl http://localhost:8080/api/accounts/1

# Create account (admin only)
curl -X POST http://localhost:8080/api/accounts \
  -d '{"initialBalance": 50000}'

# List deposits
curl -u customer1:cust123 http://localhost:8080/api/fixed-deposits

# Create deposit
curl -X POST -u customer1:cust123 http://localhost:8080/api/fixed-deposits \
  -d '{"accountId": 1, "amount": 25000, "tenure": 12, "email": "test@example.com"}'
```

---

**API Documentation Version**: 1.0  
**Last Updated**: June 2026  
**Compatible with**: Spring BankApp v1.0.0+

