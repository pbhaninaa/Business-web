package com.townrise.centralservices.controllers;

import com.townrise.centralservices.dto.ApiResponse;
import com.townrise.centralservices.entities.AuditLog;
import com.townrise.centralservices.entities.AuthenticationLog;
import com.townrise.centralservices.entities.EmailLog;
import com.townrise.centralservices.entities.PaymentLog;
import com.townrise.centralservices.repositories.AuditLogRepository;
import com.townrise.centralservices.repositories.AuthenticationLogRepository;
import com.townrise.centralservices.repositories.EmailLogRepository;
import com.townrise.centralservices.repositories.PaymentLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin(origins = "*")
public class LogsController {

    private static final Logger log = LoggerFactory.getLogger(LogsController.class);

    private final AuditLogRepository auditLogRepository;
    private final AuthenticationLogRepository authLogRepository;
    private final EmailLogRepository emailLogRepository;
    private final PaymentLogRepository paymentLogRepository;

    public LogsController(AuditLogRepository auditLogRepository,
                         AuthenticationLogRepository authLogRepository,
                         EmailLogRepository emailLogRepository,
                         PaymentLogRepository paymentLogRepository) {
        this.auditLogRepository = auditLogRepository;
        this.authLogRepository = authLogRepository;
        this.emailLogRepository = emailLogRepository;
        this.paymentLogRepository = paymentLogRepository;
    }

    /**
     * Get audit logs by system
     */
    @GetMapping("/audit/system/{systemName}")
    public ResponseEntity<ApiResponse<List<AuditLog>>> getAuditLogsBySystem(
            @PathVariable String systemName,
            @RequestParam(required = false, defaultValue = "100") int limit) {

        try {
            List<AuditLog> logs = auditLogRepository.findBySystemNameOrderByTimestampDesc(systemName);
            List<AuditLog> limitedLogs = logs.stream().limit(limit).toList();
            return ResponseEntity.ok(ApiResponse.success(limitedLogs));
        } catch (Exception e) {
            log.error("Error fetching audit logs: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch audit logs: " + e.getMessage()));
        }
    }

    /**
     * Get authentication logs by system
     */
    @GetMapping("/auth/system/{systemName}")
    public ResponseEntity<ApiResponse<List<AuthenticationLog>>> getAuthLogsBySystem(
            @PathVariable String systemName,
            @RequestParam(required = false, defaultValue = "100") int limit) {

        try {
            List<AuthenticationLog> logs = authLogRepository.findBySystemNameOrderByTimestampDesc(systemName);
            List<AuthenticationLog> limitedLogs = logs.stream().limit(limit).toList();
            return ResponseEntity.ok(ApiResponse.success(limitedLogs));
        } catch (Exception e) {
            log.error("Error fetching auth logs: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch auth logs: " + e.getMessage()));
        }
    }

    /**
     * Get email logs by system
     */
    @GetMapping("/email/system/{systemName}")
    public ResponseEntity<ApiResponse<List<EmailLog>>> getEmailLogsBySystem(
            @PathVariable String systemName,
            @RequestParam(required = false, defaultValue = "100") int limit) {

        try {
            List<EmailLog> logs = emailLogRepository.findBySystemNameOrderByTimestampDesc(systemName);
            List<EmailLog> limitedLogs = logs.stream().limit(limit).toList();
            return ResponseEntity.ok(ApiResponse.success(limitedLogs));
        } catch (Exception e) {
            log.error("Error fetching email logs: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch email logs: " + e.getMessage()));
        }
    }

    /**
     * Get payment logs by system
     */
    @GetMapping("/payment/system/{systemName}")
    public ResponseEntity<ApiResponse<List<PaymentLog>>> getPaymentLogsBySystem(
            @PathVariable String systemName,
            @RequestParam(required = false, defaultValue = "100") int limit) {

        try {
            List<PaymentLog> logs = paymentLogRepository.findBySystemNameOrderByTimestampDesc(systemName);
            List<PaymentLog> limitedLogs = logs.stream().limit(limit).toList();
            return ResponseEntity.ok(ApiResponse.success(limitedLogs));
        } catch (Exception e) {
            log.error("Error fetching payment logs: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch payment logs: " + e.getMessage()));
        }
    }

    /**
     * Get logs by date range
     */
    @GetMapping("/audit/date-range")
    public ResponseEntity<ApiResponse<List<AuditLog>>> getAuditLogsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        try {
            List<AuditLog> logs = auditLogRepository.findByTimestampBetweenOrderByTimestampDesc(start, end);
            return ResponseEntity.ok(ApiResponse.success(logs));
        } catch (Exception e) {
            log.error("Error fetching logs by date range: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch logs: " + e.getMessage()));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("Logs service is running"));
    }
}
