# TownRise Centralized Services

Centralized authentication, email, and payment services for all TownRise SaaS systems.

## Overview

This backend provides:
- **Single Sign-On (SSO)** - JWT-based authentication for all systems
- **Email Service** - SendGrid integration for all email sending
- **Payment Processing** - Centralized payment gateway integration
- **Comprehensive Logging** - Audit logs, authentication logs, email logs, payment logs, change logs

## Architecture

### Philosophy
- **Business Logic** - All authentication, email, and payment logic resides in this centralized service
- **Dual Logging** - Business maintains master logs; each SaaS system records outcomes locally
- **Stateless API** - Pure REST API with no session management

### Systems Integrated
- Wheel Hub
- MarketPlace
- Loan Shark
- Product Store

## Quick Start

### Prerequisites
- Java 21+
- Gradle 8.x
- MySQL 8.0+ (optional - H2 in-memory database works for dev)

### Running Locally

#### Option 1: H2 In-Memory Database (Fastest for Development)
```bash
./gradlew bootRun --args='--spring.profiles.active=dev'
```

Access H2 Console: http://localhost:8080/h2-console

#### Option 2: Local MySQL Database
```bash
# Setup database
mysql -u root -p < database/setup-local-mysql.sql

# Run application
./gradlew bootRun --args='--spring.profiles.active=local-mysql'
```

### Running Tests
```bash
./gradlew test
```

### Building
```bash
./gradlew build
```

## API Endpoints

### Authentication
- `POST /api/auth/generate-token` - Generate JWT token
- `POST /api/auth/validate-token` - Validate JWT token
- `POST /api/auth/log-login` - Log user login
- `POST /api/auth/log-logout` - Log user logout
- `GET /api/auth/health` - Health check

### Email
- `POST /api/email/send` - Send email via SendGrid
- `GET /api/email/health` - Health check

### Payment
- `POST /api/payment/process` - Process payment
- `GET /api/payment/{transactionId}` - Get payment details
- `GET /api/payment/system/{systemName}` - Get payment history
- `POST /api/payment/refund/{transactionId}` - Refund payment
- `GET /api/payment/health` - Health check

### Logs
- `GET /api/logs/audit/system/{systemName}` - Get audit logs
- `GET /api/logs/auth/system/{systemName}` - Get authentication logs
- `GET /api/logs/email/system/{systemName}` - Get email logs
- `GET /api/logs/payment/system/{systemName}` - Get payment logs
- `GET /api/logs/audit/date-range` - Get logs by date range
- `GET /api/logs/health` - Health check

## Configuration

### Environment Variables

```bash
# JWT Configuration
JWT_SECRET=your-secret-key-minimum-32-characters-required
JWT_EXPIRATION_MS=86400000

# Database (if using MySQL)
DATABASE_URL=jdbc:mysql://localhost:3306/townrise_central
DATABASE_USERNAME=root
DATABASE_PASSWORD=root

# SendGrid
SENDGRID_API_KEY=your-sendgrid-api-key
EMAIL_FROM=noreply@townrise.co.za

# Payment Gateway
PAYMENT_PROVIDER=peach
PAYMENT_API_KEY=your-payment-api-key
PAYMENT_MERCHANT_ID=your-merchant-id
PAYMENT_SANDBOX=true

# CORS
ALLOWED_ORIGINS=http://localhost:3000,http://localhost:5173
```

## Testing the API

### Using curl

#### Generate Token
```bash
curl -X POST http://localhost:8080/api/auth/generate-token \
  -H "Content-Type: application/json" \
  -d '{
    "systemName": "WHEEL_HUB",
    "username": "testuser",
    "userId": "user123",
    "email": "test@example.com",
    "roles": ["ROLE_USER"]
  }'
```

#### Send Email
```bash
curl -X POST http://localhost:8080/api/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "systemName": "MARKETPLACE",
    "toEmail": "user@example.com",
    "subject": "Test Email",
    "body": "This is a test email from centralized services",
    "isHtml": false,
    "purpose": "TEST"
  }'
```

#### Process Payment
```bash
curl -X POST http://localhost:8080/api/payment/process \
  -H "Content-Type: application/json" \
  -d '{
    "systemName": "PRODUCT_STORE",
    "amount": 100.00,
    "currency": "ZAR",
    "paymentMethod": "CARD",
    "userId": "user123",
    "userEmail": "user@example.com",
    "paymentPurpose": "ORDER_PAYMENT"
  }'
```

## Integration Guide for SaaS Systems

See `INTEGRATION_GUIDE.md` for detailed instructions on how to integrate your SaaS system with these centralized services.

## Database

See `database/README.md` for database setup and maintenance instructions.

## Development

### Project Structure
```
src/
├── main/
│   ├── java/com/townrise/centralservices/
│   │   ├── config/          # Spring configuration
│   │   ├── controllers/     # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entities/       # JPA entities
│   │   ├── repositories/   # Spring Data repositories
│   │   ├── security/       # JWT utilities
│   │   └── services/       # Business logic
│   └── resources/
│       ├── application.properties
│       ├── application-dev.properties
│       └── application-local-mysql.properties
└── test/                   # Unit and integration tests
```

### Adding New Features
1. Create entity in `entities/`
2. Create repository in `repositories/`
3. Create service in `services/`
4. Create DTOs in `dto/`
5. Create controller in `controllers/`
6. Add tests in `src/test/`

## Deployment

### Building for Production
```bash
./gradlew clean build
```

The JAR will be created at: `build/libs/app.jar`

### Running in Production
```bash
java -jar build/libs/app.jar --spring.profiles.active=prod
```

## Troubleshooting

### Port Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Database Connection Issues
```bash
# Verify MySQL is running
sudo service mysql status

# Check connection
mysql -u root -p -e "SHOW DATABASES;"
```

### H2 Console Not Accessible
Make sure `spring.h2.console.enabled=true` in your active profile properties.

## License

Proprietary - TownRise Holdings (Pty) Ltd
