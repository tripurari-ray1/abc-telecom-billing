# ABC Telecom Postpaid Billing System - Setup Guide

## Prerequisites

Before you begin, make sure you have the following installed:

- **Java 17 or higher**: [Download Java](https://www.oracle.com/java/technologies/downloads/#java17)
- **Node.js 18 or higher**: [Download Node.js](https://nodejs.org/)
- **MySQL 8.0 or higher**: [Download MySQL](https://dev.mysql.com/downloads/mysql/)
- **Maven 3.8 or higher**: [Download Maven](https://maven.apache.org/download.cgi)
- **Git**: [Download Git](https://git-scm.com/)
- **Docker & Docker Compose** (optional): [Download Docker](https://www.docker.com/products/docker-desktop)

## Installation Steps

### 1. Clone the Repository

```bash
git clone https://github.com/tripurari-ray1/abc-telecom-billing.git
cd abc-telecom-billing
```

### 2. Database Setup

#### Option A: Manual Setup

1. Create MySQL database:
```sql
CREATE DATABASE abc_billing_db;
CREATE USER 'billing_user'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON abc_billing_db.* TO 'billing_user'@'localhost';
FLUSH PRIVILEGES;
```

#### Option B: Docker Setup

```bash
docker run --name abc-mysql \
  -e MYSQL_ROOT_PASSWORD=password \
  -e MYSQL_DATABASE=abc_billing_db \
  -p 3306:3306 \
  -d mysql:8.0
```

### 3. Backend Setup

```bash
cd backend

# Copy environment file
cp .env.example .env

# Update .env with your database credentials
# Edit application.yml with your MySQL connection details

# Install dependencies
mvn clean install

# Run migrations and start the application
mvn spring-boot:run
```

The backend will be available at: `http://localhost:8080`

Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

### 4. Frontend Setup

```bash
cd ../frontend

# Install dependencies
npm install

# Configure environment
cp .env.example .env
# Edit .env with your API URL (should be http://localhost:8080/api/v1)

# Start development server
npm run dev
```

The frontend will be available at: `http://localhost:5173`

### 5. Docker Compose Setup (Alternative)

For a complete setup with all services:

```bash
# From project root
docker-compose up -d
```

This will start:
- MySQL database (port 3306)
- Backend API (port 8080)
- Frontend application (port 80)

Access the application at: `http://localhost`

## Configuration

### Backend Configuration

Edit `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/abc_billing_db
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: validate

app:
  jwt:
    secret: your_jwt_secret_key
    expiration: 86400000
```

### Frontend Configuration

Edit `frontend/.env`:

```env
VITE_API_URL=http://localhost:8080/api/v1
```

## Database Migrations

Flyway automatically runs migrations on startup. Database schemas and sample data are created automatically.

To manually run migrations:

```bash
mvn flyway:migrate
```

## Default Login Credentials

After setup, you can login with:

**Admin User:**
- Username: `admin`
- Password: `admin123`

**Customer Service:**
- Username: `service`
- Password: `service123`

**Finance:**
- Username: `finance`
- Password: `finance123`

**Customer 1:**
- Username: `customer1`
- Password: `password123` (must be set during registration)

## Troubleshooting

### MySQL Connection Issues

If you get a connection error:

1. Verify MySQL is running:
```bash
mysql -u root -p
```

2. Check connection string in `application.yml`

3. Verify database exists:
```sql
SHOW DATABASES;
```

### Port Already in Use

If ports are already in use:

- Backend: Change port in `application.yml` (server.port)
- Frontend: Change port in `vite.config.ts`
- MySQL: Change port in docker-compose.yml or MySQL config

### Build Failures

Clear and rebuild:

```bash
# Backend
mvn clean install

# Frontend
rm -rf node_modules package-lock.json
npm install
```

## Testing

### Backend Tests

```bash
cd backend
mvn test
```

### Frontend Tests

```bash
cd frontend
npm test
```

## Development Tips

1. **Hot Reload**: Frontend automatically hot-reloads on file changes
2. **API Debugging**: Use Swagger UI at `http://localhost:8080/swagger-ui.html`
3. **Database**: Use MySQL Workbench or DBeaver for database visualization
4. **Logs**: Check backend logs in console output

## Production Deployment

### Backend Build

```bash
cd backend
mvn clean package
java -jar target/billing-system-1.0.0.jar
```

### Frontend Build

```bash
cd frontend
npm run build
# dist folder contains production-ready files
```

### Docker Deployment

```bash
docker-compose -f docker-compose.yml up -d
```

## Security Considerations

1. Change default passwords before deployment
2. Update JWT secret with a strong key
3. Use HTTPS in production
4. Set up proper database backups
5. Configure firewall rules
6. Use environment variables for sensitive data
7. Implement rate limiting
8. Regular security updates

## Additional Resources

- [Backend README](../backend/README.md)
- [Frontend README](../frontend/README.md)
- [API Reference](./API_REFERENCE.md)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [React Documentation](https://react.dev)

## Support

For issues or questions:
- Check existing issues on GitHub
- Create a new issue with detailed information
- Contact: support@abctelecom.com

## Next Steps

1. Review API documentation at `/swagger-ui.html`
2. Create test customers and services
3. Generate sample invoices
4. Test payment processing
5. Configure email notifications
