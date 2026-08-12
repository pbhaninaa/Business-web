package com.townrise.centralservices.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "change_logs", indexes = {
    @Index(name = "idx_change_entity", columnList = "entity_type"),
    @Index(name = "idx_change_timestamp", columnList = "timestamp"),
    @Index(name = "idx_change_user", columnList = "changed_by")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChangeLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String entityType; // e.g., "EMAIL_CONFIG", "PAYMENT_CONFIG", "JWT_CONFIG", "USER"

    @Column(length = 100)
    private String entityId; // ID of the entity that was changed

    @Column(nullable = false, length = 50)
    private String changeType; // CREATE, UPDATE, DELETE

    @Column(nullable = false, length = 100)
    private String changedBy; // Username or system that made the change

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(columnDefinition = "TEXT")
    private String oldValue; // JSON representation of old state

    @Column(columnDefinition = "TEXT")
    private String newValue; // JSON representation of new state

    @Column(length = 500)
    private String description; // Human-readable description of change

    @Column(length = 100)
    private String ipAddress;

    @Column(length = 50)
    private String systemName; // Which system initiated the change

    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }
}
