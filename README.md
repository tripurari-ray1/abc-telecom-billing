# ABC Telecom Postpaid Billing System

Complete full-stack application for managing postpaid billing services with a modern Java/Spring Boot backend and React/TypeScript frontend.

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8.0+
- Maven 3.8+
- Git

### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Backend will be available at: `http://localhost:8080`

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

Frontend will be available at: `http://localhost:5173`

### Docker Setup
```bash
docker-compose up -d
```

## 📋 Features

### Authentication & Security
- JWT-based authentication
- Role-based access control (RBAC)
- Secure password encryption with BCrypt
- Token refresh mechanism

### User Management
- User registration and login
- Profile management
- Multiple user roles (Admin, Customer Service, Finance, Customer)

### Customer Management
- Customer account creation and management
- Billing address management
- Service plan assignment

### Service Management
- Multiple service plans (Voice, Data, Voice+Data, Unlimited)
- Service activation and deactivation
- Usage limits per plan

### Usage Tracking
- Real-time usage recording (Data, Minutes, SMS)
- International roaming tracking
- Overage charge calculation

### Invoice Management
- Automated invoice generation
- Invoice status tracking
- Overdue invoice identification
- Tax and discount calculations

### Payment Processing
- Multiple payment methods (Credit Card, Debit Card, Bank Transfer, etc.)
- Payment status tracking
- Payment history

## 🏗️ Project Structure

```
abc-telecom-billing/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/abctelecom/billing/
│   │   │   │   ├── BillingSystemApplication.java
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── entity/
│   │   │   │   ├── dto/
│   │   │   │   ├── security/
│   │   │   │   ├── exception/
│   │   │   │   └── util/
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── db/migration/
│   │   └── test/
│   ├── pom.xml
│   ├── Dockerfile
│   └── README.md
├── frontend/
│   ├── src/
│   │   ├── pages/
│   │   ├── components/
│   │   ├── layouts/
│   │   ├── hooks/
│   │   ├── services/
│   │   ├── store/
│   │   ├── i18n/
│   │   ├── styles/
│   │   ├── App.tsx
│   │   └── main.tsx
│   ├── index.html
│   ├── package.json
│   ├── vite.config.ts
│   ├── Dockerfile
│   ├── nginx.conf
│   └── README.md
├── docs/
│   ├── README.md
│   ├── SETUP.md
│   ├── API_REFERENCE.md
│   └── PROJECT_COMPLETION.md
├── docker-compose.yml
├── .gitignore
└── .env.example
```

## 🔌 API Endpoints

### Authentication
- `POST /api/v1/auth/register` - Register new user
- `POST /api/v1/auth/login` - Login user
- `GET /api/v1/auth/validate` - Validate JWT token

### Users
- `GET /api/v1/users` - Get all users
- `GET /api/v1/users/{id}` - Get user by ID
- `PUT /api/v1/users/{id}` - Update user
- `DELETE /api/v1/users/{id}` - Delete user

### Customers
- `GET /api/v1/customers` - Get all customers
- `GET /api/v1/customers/{id}` - Get customer by ID
- `POST /api/v1/customers` - Create customer
- `PUT /api/v1/customers/{id}` - Update customer

### Invoices
- `GET /api/v1/invoices` - Get all invoices
- `GET /api/v1/invoices/{id}` - Get invoice by ID
- `GET /api/v1/invoices/customer/{customerId}` - Get customer invoices
- `GET /api/v1/invoices/overdue` - Get overdue invoices

### Payments
- `POST /api/v1/payments` - Record payment
- `GET /api/v1/payments/{id}` - Get payment by ID
- `GET /api/v1/payments/customer/{customerId}` - Get customer payments
- `PUT /api/v1/payments/{id}/process` - Process payment

### Usage
- `POST /api/v1/usage` - Record usage
- `GET /api/v1/usage/service/{serviceId}` - Get usage by service

## 📊 Database Schema

### Core Tables
- `users` - User accounts
- `customers` - Customer profiles
- `services` - Customer services/plans
- `usage_records` - Usage tracking
- `invoices` - Billing invoices
- `payments` - Payment records

## 🔐 Security Features

- JWT authentication with expiration
- Role-based access control
- HTTPS ready configuration
- CORS configuration
- SQL injection prevention
- XSS protection headers
- CSRF token support

## 📈 Technology Stack

### Backend
- Java 17
- Spring Boot 3.2
- Spring Security
- Spring Data JPA
- MySQL 8.0
- Flyway
- JWT (JJWT)
- Swagger/OpenAPI
- Maven

### Frontend
- React 18
- TypeScript 5
- Vite
- React Router v6
- Axios
- Zustand
- i18next
- npm

## 🐳 Docker Deployment

### Using Docker Compose
```bash
docker-compose up -d
```

### Building individual images
```bash
# Backend
cd backend
docker build -t abc-telecom-backend:1.0 .

# Frontend
cd frontend
docker build -t abc-telecom-frontend:1.0 .
```

## 📝 Environment Variables

### Backend (.env)
```
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secret_key
```

### Frontend (.env)
```
VITE_API_URL=http://localhost:8080/api/v1
```

## 🧪 Testing

### Backend
```bash
cd backend
mvn test
```

### Frontend
```bash
cd frontend
npm test
```

## 📚 Documentation

- [Backend README](./backend/README.md)
- [Frontend README](./frontend/README.md)
- [Setup Guide](./docs/SETUP.md)
- [API Reference](./docs/API_REFERENCE.md)
- [Project Completion](./docs/PROJECT_COMPLETION.md)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the Apache License 2.0 - see the [LICENSE](LICENSE) file for details.

## 📞 Support

For support and inquiries, please contact:
- Email: support@abctelecom.com
- Website: https://www.abctelecom.com

## 🎯 Project Stats

- **Backend Files**: 47 Java files
- **Frontend Files**: 14 TypeScript/TSX files
- **Database Tables**: 6 core tables
- **API Endpoints**: 20+ REST endpoints
- **Lines of Code**: 10,000+

---

**Project Version**: 1.0.0  
**Last Updated**: December 2024
