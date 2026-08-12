package com.townrise.centralservices.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs", indexes = {
    @Index(name = "idx_audit_system", columnList = "system_name"),
    @Index(name = "idx_audit_action", columnList = "action_type"),
    @Index(name = "idx_audit_timestamp", columnList = "timestamp"),
    @Index(name = "idx_audit_user", columnList = "username")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String systemName; // e.g., "WHEEL_HUB", "MARKETPLACE", "LOAN_SHARK", "PRODUCT_STORE"

    @Column(nullable = false, length = 100)
    private String actionType; // e.g., "LOGIN", "LOGOUT", "EMAIL_SENT", "PAYMENT_PROCESSED", "API_CALL"

    @Column(length = 100)
    private String username; // User who performed the action (if applicable)

    @Column(length = 100)
    private String endpoint; // API endpoint called

    @Column(length = 20)
    private String httpMethod; // GET, POST, PUT, DELETE

    @Column(columnDefinition = "TEXT")
    private String requestPayload; // Request body (sensitive data should be masked)

    @Column(columnDefinition = "TEXT")
    private String responsePayload; // Response body

    @Column
    private Integer httpStatus; // HTTP status code

    @Column(length = 100)
    private String ipAddress; // Client IP address

    @Column(length = 500)
    private String userAgent; // Client user agent

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column
    private Long durationMs; // Request duration in milliseconds

    @Column(columnDefinition = "TEXT")
    private String errorMessage; // Error message if action failed

    @Column(length = 50)
    private String transactionId; // For correlating related actions

    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }
}
