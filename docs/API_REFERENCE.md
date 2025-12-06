# ABC Telecom Postpaid Billing System - API Reference

## Base URL

```
http://localhost:8080/api/v1
```

## Authentication

All endpoints (except `/auth/*`) require a valid JWT token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

## Response Format

All responses follow this format:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": {},
  "timestamp": "2024-01-01T12:00:00",
  "path": "/api/v1/endpoint"
}
```

---

## Authentication Endpoints

### Register User
**POST** `/auth/register`

**Request:**
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "securePassword123",
  "confirmPassword": "securePassword123",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+1234567890"
}
```

**Response:** `201 Created`
```json
{
  "token": "jwt_token_here",
  "refreshToken": "refresh_token_here",
  "userId": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "role": "CUSTOMER",
  "message": "User registered successfully"
}
```

### Login User
**POST** `/auth/login`

**Request:**
```json
{
  "username": "john_doe",
  "password": "securePassword123"
}
```

**Response:** `200 OK`
```json
{
  "token": "jwt_token_here",
  "refreshToken": "refresh_token_here",
  "userId": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "role": "CUSTOMER",
  "message": "Login successful"
}
```

### Validate Token
**GET** `/auth/validate`

**Headers:**
```
Authorization: Bearer <token>
```

**Response:** `200 OK`
```json
{
  "success": true,
  "data": true
}
```

---

## User Endpoints

### Get All Users
**GET** `/users`

**Authorization:** Admin only

**Response:** `200 OK`
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "username": "admin",
      "email": "admin@example.com",
      "firstName": "Admin",
      "lastName": "User",
      "phoneNumber": "+1234567890",
      "role": "ADMIN",
      "active": true,
      "createdAt": "2024-01-01T10:00:00",
      "updatedAt": "2024-01-01T10:00:00"
    }
  ]
}
```

### Get User by ID
**GET** `/users/{id}`

**Response:** `200 OK`
```json
{
  "success": true,
  "data": {
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "+1234567890",
    "role": "CUSTOMER",
    "active": true,
    "createdAt": "2024-01-01T10:00:00",
    "updatedAt": "2024-01-01T10:00:00"
  }
}
```

### Update User
**PUT** `/users/{id}`

**Request:**
```json
{
  "firstName": "John",
  "lastName": "Smith",
  "phoneNumber": "+9876543210",
  "email": "john.smith@example.com"
}
```

**Response:** `200 OK`

### Delete User
**DELETE** `/users/{id}`

**Authorization:** Admin only

**Response:** `200 OK`

---

## Customer Endpoints

### Create Customer
**POST** `/customers`

**Request:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "phoneNumber": "+1234567890",
  "nationalId": "123-45-6789",
  "billingAddress": "123 Main St",
  "city": "New York",
  "country": "USA",
  "postalCode": "10001",
  "billingCycleDay": 1,
  "paymentMethod": "CREDIT_CARD"
}
```

**Query Parameters:**
- `userId` (required): User ID to associate with customer

**Response:** `201 Created`
```json
{
  "success": true,
  "data": {
    "id": 1,
    "accountNumber": "ACC-XXXXX",
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "phoneNumber": "+1234567890",
    "billingAddress": "123 Main St",
    "city": "New York",
    "country": "USA",
    "postalCode": "10001",
    "registrationDate": "2024-01-01",
    "status": "ACTIVE",
    "billingCycleDay": 1,
    "paymentMethod": "CREDIT_CARD"
  }
}
```

### Get All Customers
**GET** `/customers`

**Response:** `200 OK`
```json
{
  "success": true,
  "data": [...]
}
```

### Get Customer by ID
**GET** `/customers/{id}`

**Response:** `200 OK`

### Get Customer by Account Number
**GET** `/customers/account/{accountNumber}`

**Response:** `200 OK`

### Update Customer
**PUT** `/customers/{id}`

**Request:** Same as Create Customer

**Response:** `200 OK`

---

## Invoice Endpoints

### Get All Invoices
**GET** `/invoices`

**Response:** `200 OK`
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "invoiceNumber": "INV-XXX",
      "accountNumber": "ACC-XXX",
      "invoiceDate": "2024-01-01",
      "billingPeriodStart": "2023-12-01",
      "billingPeriodEnd": "2023-12-31",
      "dueDate": "2024-01-31",
      "subtotal": 99.99,
      "taxAmount": 10.00,
      "discountAmount": 0.00,
      "totalAmount": 109.99,
      "paidAmount": 0.00,
      "status": "ISSUED",
      "paymentStatus": "UNPAID",
      "description": "Monthly billing"
    }
  ]
}
```

### Get Invoice by ID
**GET** `/invoices/{id}`

**Response:** `200 OK`

### Get Customer Invoices
**GET** `/invoices/customer/{customerId}`

**Response:** `200 OK`

### Get Overdue Invoices
**GET** `/invoices/overdue`

**Authorization:** Admin, Finance only

**Response:** `200 OK`

---

## Payment Endpoints

### Record Payment
**POST** `/payments`

**Request:**
```json
{
  "accountNumber": "ACC-XXXXX",
  "paymentAmount": 150.00,
  "paymentMethod": "CREDIT_CARD",
  "referenceNumber": "REF-12345",
  "paymentGateway": "Stripe",
  "remarks": "Payment for invoice XXX"
}
```

**Response:** `201 Created`
```json
{
  "success": true,
  "data": {
    "id": 1,
    "transactionId": "TXN-XXXXX",
    "accountNumber": "ACC-XXXXX",
    "paymentAmount": 150.00,
    "paymentDate": "2024-01-15T10:30:00",
    "paymentMethod": "CREDIT_CARD",
    "status": "PENDING",
    "referenceNumber": "REF-12345",
    "paymentGateway": "Stripe",
    "remarks": "Payment for invoice XXX"
  }
}
```

### Get Payment by ID
**GET** `/payments/{id}`

**Response:** `200 OK`

### Get Customer Payments
**GET** `/payments/customer/{customerId}`

**Response:** `200 OK`

### Get Completed Payments
**GET** `/payments/customer/{customerId}/completed`

**Response:** `200 OK`

### Process Payment
**PUT** `/payments/{id}/process`

**Authorization:** Admin, Finance only

**Response:** `200 OK`

---

## Usage Endpoints

### Record Usage
**POST** `/usage`

**Request:**
```json
{
  "phoneNumber": "+1234567890",
  "dataUsedMb": 2048,
  "minutesUsed": 500,
  "smsSent": 100,
  "internationalMinutes": 50,
  "roamingDataMb": 512
}
```

**Response:** `201 Created`

### Get Usage by Service
**GET** `/usage/service/{serviceId}`

**Response:** `200 OK`

### Get Usage by Date Range
**GET** `/usage/service/{serviceId}/range?startDate=2024-01-01&endDate=2024-01-31`

**Response:** `200 OK`

---

## Error Responses

### 400 Bad Request
```json
{
  "status": 400,
  "errorCode": "INVALID_ARGUMENT",
  "message": "Invalid input provided",
  "timestamp": "2024-01-01T12:00:00"
}
```

### 401 Unauthorized
```json
{
  "status": 401,
  "errorCode": "UNAUTHORIZED",
  "message": "Unauthorized access",
  "timestamp": "2024-01-01T12:00:00"
}
```

### 403 Forbidden
```json
{
  "status": 403,
  "errorCode": "FORBIDDEN",
  "message": "Access denied",
  "timestamp": "2024-01-01T12:00:00"
}
```

### 404 Not Found
```json
{
  "status": 404,
  "errorCode": "NOT_FOUND",
  "message": "Resource not found",
  "timestamp": "2024-01-01T12:00:00"
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "errorCode": "INTERNAL_ERROR",
  "message": "An unexpected error occurred",
  "timestamp": "2024-01-01T12:00:00"
}
```

---

## HTTP Status Codes

| Code | Meaning |
|------|---------|
| 200 | OK - Request successful |
| 201 | Created - Resource created |
| 400 | Bad Request - Invalid input |
| 401 | Unauthorized - Authentication required |
| 403 | Forbidden - Insufficient permissions |
| 404 | Not Found - Resource not found |
| 409 | Conflict - Resource already exists |
| 500 | Internal Server Error |

---

## User Roles and Permissions

| Role | Permissions |
|------|-------------|
| ADMIN | Full system access |
| CUSTOMER_SERVICE | Manage customers, view invoices |
| FINANCE | Manage payments, view invoices |
| CUSTOMER | View own account, invoices, payments |

---

## Rate Limiting

API rate limits: 1000 requests per hour per IP address

---

## Pagination

For list endpoints, add query parameters:

```
GET /api/v1/invoices?page=0&size=20&sort=createdAt,desc
```

---

## API Documentation

Interactive API documentation available at:
```
http://localhost:8080/swagger-ui.html
```

---

## Changelog

### Version 1.0.0 (December 2024)
- Initial release
- All core features implemented
- Full documentation included
