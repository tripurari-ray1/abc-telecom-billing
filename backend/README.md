# ABC Telecom Postpaid Billing System - Backend

A comprehensive Spring Boot REST API for managing postpaid billing services for ABC Telecom.

## Features

- **User Management**: Authentication, authorization, and user profile management
- **Customer Management**: Customer accounts, billing addresses, and contact information
- **Service Management**: Mobile service plans and activation tracking
- **Usage Tracking**: Data, minutes, and SMS usage recording
- **Invoice Management**: Automated invoice generation and tracking
- **Payment Processing**: Payment recording and tracking
- **Security**: JWT-based authentication and role-based access control
- **API Documentation**: Swagger/OpenAPI documentation

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- MySQL 8.0
- JWT (JSON Web Tokens)
- Flyway (Database migrations)
- Swagger/OpenAPI
- Maven

## Prerequisites

- Java 17+
- MySQL 8.0+
- Maven 3.8+
- Git

## Installation

1. Clone the repository:
```bash
git clone https://github.com/tripurari-ray1/abc-telecom-billing.git
cd abc-telecom-billing/backend
```

2. Configure database:
Update `application.yml` with your MySQL connection details:
```yaml
datasource:
  url: jdbc:mysql://localhost:3306/abc_billing_db
  username: root
  password: your_password
```

3. Build the project:
```bash
mvn clean build
```

4. Run the application:
```bash
mvn spring-boot:run
```

## API Documentation

Once the application is running, access Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## Project Structure

```
backend/
├── src/main/java/com/abctelecom/billing/
│   ├── BillingSystemApplication.java
│   ├── config/
│   │   ├── SecurityConfig.java
│   │   └── OpenApiConfig.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   ├── CustomerController.java
│   │   ├── UsageController.java
│   │   ├── InvoiceController.java
│   │   └── PaymentController.java
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── UserService.java
│   │   ├── CustomerService.java
│   │   ├── UsageService.java
│   │   ├── InvoiceService.java
│   │   └── PaymentService.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── CustomerRepository.java
│   │   ├── ServiceRepository.java
│   │   ├── UsageRecordRepository.java
│   │   ├── InvoiceRepository.java
│   │   └── PaymentRepository.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── Customer.java
│   │   ├── Service.java
│   │   ├── UsageRecord.java
│   │   ├── Invoice.java
│   │   └── Payment.java
│   ├── dto/
│   ├── security/
│   ├── exception/
│   └── util/
├── src/test/java/
├── src/main/resources/
│   ├── application.yml
│   └── db/migration/
└── pom.xml
```

## Environment Variables

```
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secret_key
```

## API Endpoints

### Authentication
- POST `/api/v1/auth/register` - Register new user
- POST `/api/v1/auth/login` - Login user
- GET `/api/v1/auth/validate` - Validate JWT token

### Users
- GET `/api/v1/users/{id}` - Get user by ID
- GET `/api/v1/users` - Get all users (Admin only)
- PUT `/api/v1/users/{id}` - Update user
- DELETE `/api/v1/users/{id}` - Delete user (Admin only)

### Customers
- POST `/api/v1/customers` - Create customer
- GET `/api/v1/customers/{id}` - Get customer by ID
- GET `/api/v1/customers` - Get all customers
- PUT `/api/v1/customers/{id}` - Update customer

### Usage Records
- POST `/api/v1/usage` - Record usage
- GET `/api/v1/usage/service/{serviceId}` - Get usage by service
- GET `/api/v1/usage/service/{serviceId}/range` - Get usage by date range

### Invoices
- GET `/api/v1/invoices/{id}` - Get invoice by ID
- GET `/api/v1/invoices/customer/{customerId}` - Get customer invoices
- GET `/api/v1/invoices/overdue` - Get overdue invoices

### Payments
- POST `/api/v1/payments` - Record payment
- GET `/api/v1/payments/{id}` - Get payment by ID
- GET `/api/v1/payments/customer/{customerId}` - Get customer payments
- PUT `/api/v1/payments/{id}/process` - Process payment

## License

This project is licensed under the Apache License 2.0 - see the LICENSE file for details.

## Support

For support, email support@abctelecom.com
