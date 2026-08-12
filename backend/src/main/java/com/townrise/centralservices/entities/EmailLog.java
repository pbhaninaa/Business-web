package com.townrise.centralservices.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_logs", indexes = {
    @Index(name = "idx_email_system", columnList = "system_name"),
    @Index(name = "idx_email_to", columnList = "to_email"),
    @Index(name = "idx_email_status", columnList = "status"),
    @Index(name = "idx_email_timestamp", columnList = "timestamp")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String systemName; // Which SaaS system requested this email

    @Column(nullable = false, length = 255)
    private String toEmail;

    @Column(length = 255)
    private String fromEmail;

    @Column(nullable = false, length = 500)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Column
    private Boolean isHtml;

    @Column(nullable = false, length = 20)
    private String status; // SUCCESS, FAILED, PENDING

    @Column(length = 100)
    private String sendgridMessageId; // SendGrid response ID

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column
    private LocalDateTime sentAt;

    @Column(length = 50)
    private String emailPurpose; // e.g., "OTP", "PASSWORD_RESET", "ORDER_CONFIRMATION"

    @Column(length = 50)
    private String transactionId;

    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }
}
