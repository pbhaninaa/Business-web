# Database Setup Guide

## Local MySQL Setup

### Prerequisites
- MySQL 8.0+ installed and running
- MySQL command-line client or MySQL Workbench

### Option 1: Using MySQL Command Line

```bash
# Login to MySQL
mysql -u root -p

# Run the setup script
source setup-local-mysql.sql

# Or if you're in the database directory:
mysql -u root -p < setup-local-mysql.sql
```

### Option 2: Using H2 In-Memory Database (Default for Dev)

No setup required! Just run the application with the `dev` profile:

```bash
./gradlew bootRun --args='--spring.profiles.active=dev'
```

Access H2 Console at: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:townrise_central_dev`
- Username: `sa`
- Password: (leave blank)

### Option 3: Using MySQL for Local Development

1. Create the database:
```bash
mysql -u root -p < database/setup-local-mysql.sql
```

2. Update `src/main/resources/application-local-mysql.properties` with your MySQL credentials

3. Run the application:
```bash
./gradlew bootRun --args='--spring.profiles.active=local-mysql'
```

## Database Schema

The application will automatically create the following tables:

### Core Tables
- `audit_logs` - Complete audit trail of all API calls and actions
- `authentication_logs` - Login, logout, token validation history
- `email_logs` - All email sending activity
- `payment_logs` - All payment transactions
- `change_logs` - Configuration and data change history

### Indexes
All tables have indexes on:
- `system_name` - Which SaaS system made the request
- `timestamp` - When the action occurred
- Additional indexes for common query patterns

## Backup and Maintenance

### Backup
```bash
mysqldump -u root -p townrise_central > backup_$(date +%Y%m%d).sql
```

### Restore
```bash
mysql -u root -p townrise_central < backup_20260812.sql
```

### Clean Old Logs (Run Manually or Schedule)
The application has built-in log cleanup based on retention policies configured in `application.properties`:
- Audit logs: 730 days (2 years)
- Email logs: 365 days (1 year)
- Payment logs: 2190 days (6 years)
- Authentication logs: 730 days (2 years)
