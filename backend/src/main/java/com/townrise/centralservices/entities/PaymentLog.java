package com.townrise.centralservices.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_logs", indexes = {
    @Index(name = "idx_payment_system", columnList = "system_name"),
    @Index(name = "idx_payment_status", columnList = "status"),
    @Index(name = "idx_payment_timestamp", columnList = "timestamp"),
    @Index(name = "idx_payment_transaction", columnList = "transaction_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String systemName;

    @Column(nullable = false, unique = true, length = 100)
    private String transactionId; // Unique transaction ID from payment gateway

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false, length = 10)
    private String currency; // e.g., "ZAR", "USD"

    @Column(nullable = false, length = 50)
    private String paymentMethod; // e.g., "CARD", "EFT", "WALLET"

    @Column(length = 100)
    private String userId; // User who made the payment

    @Column(length = 255)
    private String userEmail;

    @Column(nullable = false, length = 20)
    private String status; // SUCCESS, FAILED, PENDING, REFUNDED

    @Column(length = 100)
    private String gatewayTransactionId; // Payment gateway's transaction ID

    @Column(length = 100)
    private String gatewayReference;

    @Column(columnDefinition = "TEXT")
    private String gatewayResponse;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column
    private LocalDateTime processedAt;

    @Column(length = 50)
    private String paymentPurpose; // e.g., "SUBSCRIPTION", "ORDER", "SERVICE_FEE"

    @Column(columnDefinition = "TEXT")
    private String metadata; // JSON string for additional info

    @Column(length = 100)
    private String ipAddress;

    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }
}
