# Integration Guide for SaaS Systems

This guide explains how to integrate your SaaS system with the TownRise Centralized Services.

## Overview

Instead of managing authentication, emails, and payments locally, your SaaS system will:
1. **Call** the centralized API for these operations
2. **Receive** a response with the outcome
3. **Record** the outcome in your local database for audit trails

## Architecture Flow

```
Your SaaS System → Central Services API → SendGrid/Payment Gateway
                ↓
        Record outcome in local DB
```

## 1. Authentication Integration

### Generating Tokens (User Login)

When a user logs in to your system:

```java
// 1. Validate user credentials locally (your existing logic)
User user = userService.validateCredentials(username, password);

if (user != null) {
    // 2. Call centralized service to generate JWT token
    String centralApiUrl = "http://localhost:8080/api/auth/generate-token";

    Map<String, Object> request = Map.of(
        "systemName", "WHEEL_HUB",  // Your system name
        "username", user.getUsername(),
        "userId", user.getId().toString(),
        "email", user.getEmail(),
        "roles", user.getRoles()
    );

    // Make HTTP POST request
    HttpResponse<String> response = httpClient.post(centralApiUrl, request);

    // 3. Parse response
    AuthResponse authResponse = parseJson(response.body());

    if (authResponse.isSuccess()) {
        String jwtToken = authResponse.getToken();

        // 4. Record in YOUR local database
        yourDatabase.insert("authentication_events", Map.of(
            "user_id", user.getId(),
            "action", "LOGIN",
            "status", "SUCCESS",
            "timestamp", LocalDateTime.now(),
            "ip_address", request.getRemoteAddr()
        ));

        // 5. Return token to client
        return jwtToken;
    }
}
```

### Validating Tokens (Protected Routes)

When a request comes with a JWT token:

```java
// 1. Extract token from request header
String token = request.getHeader("Authorization").replace("Bearer ", "");

// 2. Call centralized service to validate
String centralApiUrl = "http://localhost:8080/api/auth/validate-token";

Map<String, Object> request = Map.of(
    "systemName", "WHEEL_HUB",
    "token", token
);

HttpResponse<String> response = httpClient.post(centralApiUrl, request);
TokenValidationResponse validationResponse = parseJson(response.body());

// 3. Check if valid
if (validationResponse.isValid()) {
    // Token is valid, proceed with request
    String username = validationResponse.getUsername();
    List<String> roles = validationResponse.getRoles();

    // Continue processing request...
} else {
    // Token invalid, reject request
    return Response.status(401).build();
}
```

## 2. Email Integration

### Sending Emails

Replace your local email sending code with a call to centralized service:

```java
// BEFORE (Old Way):
emailService.sendEmail(toEmail, subject, body);

// AFTER (Centralized Way):
String centralApiUrl = "http://localhost:8080/api/email/send";

Map<String, Object> request = Map.of(
    "systemName", "MARKETPLACE",
    "toEmail", "customer@example.com",
    "subject", "Order Confirmation",
    "body", orderConfirmationHtml,
    "isHtml", true,
    "purpose", "ORDER_CONFIRMATION"
);

// 1. Call centralized API
HttpResponse<String> response = httpClient.post(centralApiUrl, request);
EmailResponse emailResponse = parseJson(response.body());

// 2. Record outcome in YOUR local database
yourDatabase.insert("email_history", Map.of(
    "to_email", "customer@example.com",
    "subject", "Order Confirmation",
    "status", emailResponse.isSuccess() ? "SUCCESS" : "FAILED",
    "sendgrid_message_id", emailResponse.getSendgridMessageId(),
    "timestamp", LocalDateTime.now(),
    "error_message", emailResponse.getMessage()
));

// 3. Handle success/failure in your business logic
if (!emailResponse.isSuccess()) {
    log.error("Failed to send email: " + emailResponse.getMessage());
}
```

## 3. Payment Integration

### Processing Payments

Replace your local payment processing with centralized service:

```java
// 1. Call centralized payment API
String centralApiUrl = "http://localhost:8080/api/payment/process";

Map<String, Object> request = Map.of(
    "systemName", "PRODUCT_STORE",
    "amount", BigDecimal.valueOf(250.00),
    "currency", "ZAR",
    "paymentMethod", "CARD",
    "userId", order.getUserId(),
    "userEmail", order.getUserEmail(),
    "paymentPurpose", "PRODUCT_PURCHASE",
    "metadata", "{\"orderId\": \"" + order.getId() + "\"}"
);

HttpResponse<String> response = httpClient.post(centralApiUrl, request);
PaymentResponse paymentResponse = parseJson(response.body());

// 2. Record outcome in YOUR local database
yourDatabase.insert("payment_transactions", Map.of(
    "order_id", order.getId(),
    "central_transaction_id", paymentResponse.getTransactionId(),
    "amount", paymentResponse.getAmount(),
    "currency", paymentResponse.getCurrency(),
    "status", paymentResponse.getStatus(),
    "gateway_transaction_id", paymentResponse.getGatewayTransactionId(),
    "timestamp", LocalDateTime.now()
));

// 3. Update order status based on payment result
if (paymentResponse.isSuccess()) {
    order.setStatus("PAID");
    order.setPaymentTransactionId(paymentResponse.getTransactionId());
    orderRepository.save(order);
} else {
    order.setStatus("PAYMENT_FAILED");
    order.setPaymentError(paymentResponse.getMessage());
    orderRepository.save(order);
}
```

## 4. Creating HTTP Client Utility

Create a reusable HTTP client for your system:

### Java/Spring Boot Example

```java
@Service
public class CentralServicesClient {

    @Value("${central.services.url}")
    private String centralServicesUrl;

    private final RestTemplate restTemplate;

    public CentralServicesClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public AuthenticationResponse generateToken(String username, String userId,
                                               String email, List<String> roles) {
        String url = centralServicesUrl + "/api/auth/generate-token";

        AuthenticationRequest request = new AuthenticationRequest();
        request.setSystemName("YOUR_SYSTEM_NAME");
        request.setUsername(username);
        request.setUserId(userId);
        request.setEmail(email);
        request.setRoles(roles);

        return restTemplate.postForObject(url, request, AuthenticationResponse.class);
    }

    public EmailResponse sendEmail(String toEmail, String subject,
                                   String body, boolean isHtml, String purpose) {
        String url = centralServicesUrl + "/api/email/send";

        EmailRequest request = new EmailRequest();
        request.setSystemName("YOUR_SYSTEM_NAME");
        request.setToEmail(toEmail);
        request.setSubject(subject);
        request.setBody(body);
        request.setHtml(isHtml);
        request.setPurpose(purpose);

        return restTemplate.postForObject(url, request, EmailResponse.class);
    }

    public PaymentResponse processPayment(BigDecimal amount, String currency,
                                         String paymentMethod, String userId,
                                         String userEmail, String purpose) {
        String url = centralServicesUrl + "/api/payment/process";

        PaymentRequest request = new PaymentRequest();
        request.setSystemName("YOUR_SYSTEM_NAME");
        request.setAmount(amount);
        request.setCurrency(currency);
        request.setPaymentMethod(paymentMethod);
        request.setUserId(userId);
        request.setUserEmail(userEmail);
        request.setPaymentPurpose(purpose);

        return restTemplate.postForObject(url, request, PaymentResponse.class);
    }
}
```

### Configuration

Add to your `application.properties`:

```properties
# Centralized Services Configuration
central.services.url=http://localhost:8080

# For production
# central.services.url=https://central.townrise.co.za
```

## 5. Local Database Schema for Recording Outcomes

Each SaaS system should maintain its own tables to record outcomes:

### Authentication Events Table
```sql
CREATE TABLE authentication_events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    action VARCHAR(50),
    status VARCHAR(20),
    timestamp DATETIME,
    ip_address VARCHAR(100)
);
```

### Email History Table
```sql
CREATE TABLE email_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    to_email VARCHAR(255),
    subject VARCHAR(500),
    status VARCHAR(20),
    sendgrid_message_id VARCHAR(100),
    timestamp DATETIME,
    error_message TEXT
);
```

### Payment Transactions Table
```sql
CREATE TABLE payment_transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    central_transaction_id VARCHAR(100),
    amount DECIMAL(19,2),
    currency VARCHAR(10),
    status VARCHAR(20),
    gateway_transaction_id VARCHAR(100),
    timestamp DATETIME
);
```

## 6. Error Handling

Always handle errors from the centralized service:

```java
try {
    EmailResponse response = centralServicesClient.sendEmail(...);

    if (response.isSuccess()) {
        // Success - record in DB
    } else {
        // Failed - record error and handle gracefully
        log.error("Email failed: " + response.getMessage());
        // Maybe show user a message, retry later, etc.
    }

} catch (Exception e) {
    // Centralized service unreachable
    log.error("Cannot reach centralized services", e);
    // Handle gracefully - maybe use local fallback or queue for retry
}
```

## 7. Testing Integration

### Local Testing
1. Start centralized services: `cd Business/townrise-holdings/backend && ./gradlew bootRun`
2. Start your SaaS system
3. Test authentication, email, and payment flows
4. Verify records in both databases (centralized + your local DB)

### Using Postman/curl
Test centralized endpoints directly before integrating:

```bash
# Generate token
curl -X POST http://localhost:8080/api/auth/generate-token \
  -H "Content-Type: application/json" \
  -d '{"systemName":"WHEEL_HUB","username":"test","roles":["USER"]}'
```

## Next Steps

1. Update your system name constant throughout your codebase
2. Create the `CentralServicesClient` utility class
3. Replace email sending code with centralized calls
4. Replace payment processing with centralized calls
5. Update authentication to use centralized JWT generation
6. Test thoroughly
7. Deploy both systems together

## Support

For questions or issues, contact the TownRise development team.
