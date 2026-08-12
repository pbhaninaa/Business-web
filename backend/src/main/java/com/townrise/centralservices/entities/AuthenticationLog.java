package com.townrise.centralservices.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "authentication_logs", indexes = {
    @Index(name = "idx_auth_system", columnList = "system_name"),
    @Index(name = "idx_auth_username", columnList = "username"),
    @Index(name = "idx_auth_status", columnList = "status"),
    @Index(name = "idx_auth_timestamp", columnList = "timestamp")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthenticationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String systemName;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(length = 255)
    private String email;

    @Column(nullable = false, length = 50)
    private String actionType; // LOGIN, LOGOUT, TOKEN_VALIDATION, TOKEN_REFRESH, PASSWORD_RESET

    @Column(nullable = false, length = 20)
    private String status; // SUCCESS, FAILED

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    @Column(length = 100)
    private String ipAddress;

    @Column(length = 500)
    private String userAgent;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(length = 100)
    private String tokenId; // JWT token ID or session ID

    @Column
    private LocalDateTime tokenExpiresAt;

    @Column(length = 50)
    private String failureReason; // e.g., "INVALID_CREDENTIALS", "ACCOUNT_LOCKED", "TOKEN_EXPIRED"

    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }
}
