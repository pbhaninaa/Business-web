package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.AuditLog;
import com.townrise.centralservices.repositories.AuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditLogService {

    private static final Logger log = LoggerFactory.getLogger(AuditLogService.class);

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Async
    @Transactional
    public void logApiCall(String systemName, String endpoint, String httpMethod, String username,
                          String requestPayload, String responsePayload, Integer httpStatus,
                          Long durationMs, String ipAddress, String userAgent, String transactionId) {
        try {
            AuditLog auditLog = AuditLog.builder()
                    .systemName(systemName)
                    .actionType("API_CALL")
                    .endpoint(endpoint)
                    .httpMethod(httpMethod)
                    .username(username)
                    .requestPayload(maskSensitiveData(requestPayload))
                    .responsePayload(maskSensitiveData(responsePayload))
                    .httpStatus(httpStatus)
                    .durationMs(durationMs)
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .transactionId(transactionId)
                    .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log created for {} {} from {}", httpMethod, endpoint, systemName);
        } catch (Exception e) {
            log.error("Failed to create audit log: {}", e.getMessage(), e);
        }
    }

    @Async
    @Transactional
    public void logAction(String systemName, String actionType, String username, String description, String transactionId) {
        try {
            AuditLog auditLog = AuditLog.builder()
                    .systemName(systemName)
                    .actionType(actionType)
                    .username(username)
                    .responsePayload(description)
                    .transactionId(transactionId)
                    .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log created: {} - {} by {}", actionType, systemName, username);
        } catch (Exception e) {
            log.error("Failed to create audit log: {}", e.getMessage(), e);
        }
    }

    @Async
    @Transactional
    public void logEmailRequest(String systemName, String toEmail, String subject) {
        try {
            AuditLog auditLog = AuditLog.builder()
                    .systemName(systemName)
                    .actionType("EMAIL_REQUEST")
                    .responsePayload("Email to: " + toEmail + ", Subject: " + subject)
                    .build();

            auditLogRepository.save(auditLog);
        } catch (Exception e) {
            log.error("Failed to create email audit log: {}", e.getMessage(), e);
        }
    }

    @Async
    @Transactional
    public void logPaymentRequest(String systemName, String username, String transactionId, String amount) {
        try {
            AuditLog auditLog = AuditLog.builder()
                    .systemName(systemName)
                    .actionType("PAYMENT_REQUEST")
                    .username(username)
                    .transactionId(transactionId)
                    .responsePayload("Payment amount: " + amount)
                    .build();

            auditLogRepository.save(auditLog);
        } catch (Exception e) {
            log.error("Failed to create payment audit log: {}", e.getMessage(), e);
        }
    }

    public List<AuditLog> getAuditLogsBySystem(String systemName) {
        return auditLogRepository.findBySystemNameOrderByTimestampDesc(systemName);
    }

    public List<AuditLog> getAuditLogsByUsername(String username) {
        return auditLogRepository.findByUsernameOrderByTimestampDesc(username);
    }

    public List<AuditLog> getAuditLogsByDateRange(LocalDateTime start, LocalDateTime end) {
        return auditLogRepository.findByTimestampBetweenOrderByTimestampDesc(start, end);
    }

    /**
     * Mask sensitive data in payloads
     */
    private String maskSensitiveData(String payload) {
        if (payload == null || payload.isBlank()) {
            return payload;
        }

        // Mask password fields
        String masked = payload.replaceAll("(\"password\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3");
        // Mask token fields
        masked = masked.replaceAll("(\"token\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3");
        // Mask API keys
        masked = masked.replaceAll("(\"apiKey\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3");
        // Mask credit card numbers
        masked = masked.replaceAll("(\"cardNumber\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3");

        return masked;
    }

    @Transactional
    public void cleanupOldLogs(int retentionDays) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(retentionDays);
        auditLogRepository.deleteByTimestampBefore(cutoffDate);
        log.info("Cleaned up audit logs older than {} days", retentionDays);
    }
}
