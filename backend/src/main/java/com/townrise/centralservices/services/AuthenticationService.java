package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.AuthenticationLog;
import com.townrise.centralservices.repositories.AuthenticationLogRepository;
import com.townrise.centralservices.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

/**
 * Centralized authentication service for all TownRise SaaS systems.
 * Handles JWT token generation, validation, and authentication logging.
 */
@Service
public class AuthenticationService {

    private static final Logger log = LoggerFactory.getLogger(AuthenticationService.class);

    private final JwtUtil jwtUtil;
    private final AuthenticationLogRepository authLogRepository;
    private final AuditLogService auditLogService;

    public AuthenticationService(JwtUtil jwtUtil,
                                 AuthenticationLogRepository authLogRepository,
                                 AuditLogService auditLogService) {
        this.jwtUtil = jwtUtil;
        this.authLogRepository = authLogRepository;
        this.auditLogService = auditLogService;
    }

    /**
     * Generate authentication token for a user
     */
    @Transactional
    public String generateToken(String systemName, String username, String userId, String email,
                                List<String> roles, String ipAddress, String userAgent) {
        try {
            String token = jwtUtil.generateToken(username, roles, systemName, userId, email);
            Date expirationDate = jwtUtil.getExpirationDate(token).orElse(null);

            // Log successful token generation
            AuthenticationLog authLog = AuthenticationLog.builder()
                    .systemName(systemName)
                    .username(username)
                    .email(email)
                    .actionType("TOKEN_GENERATION")
                    .status("SUCCESS")
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .tokenExpiresAt(expirationDate != null ?
                            LocalDateTime.ofInstant(expirationDate.toInstant(), ZoneId.systemDefault()) : null)
                    .build();
            authLogRepository.save(authLog);

            auditLogService.logAction(systemName, "TOKEN_GENERATED", username,
                    "Token generated for user: " + username, null);

            log.info("[{}] Token generated for user: {}", systemName, username);
            return token;
        } catch (Exception e) {
            log.error("[{}] Failed to generate token for user {}: {}", systemName, username, e.getMessage(), e);

            AuthenticationLog authLog = AuthenticationLog.builder()
                    .systemName(systemName)
                    .username(username)
                    .email(email)
                    .actionType("TOKEN_GENERATION")
                    .status("FAILED")
                    .errorMessage(e.getMessage())
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .build();
            authLogRepository.save(authLog);

            throw new RuntimeException("Failed to generate token", e);
        }
    }

    /**
     * Validate authentication token
     */
    @Transactional
    public boolean validateToken(String systemName, String token, String ipAddress, String userAgent) {
        try {
            boolean isValid = jwtUtil.isTokenValid(token);
            String username = null;

            if (isValid) {
                username = jwtUtil.extractUsername(token);

                AuthenticationLog authLog = AuthenticationLog.builder()
                        .systemName(systemName)
                        .username(username)
                        .actionType("TOKEN_VALIDATION")
                        .status("SUCCESS")
                        .ipAddress(ipAddress)
                        .userAgent(userAgent)
                        .build();
                authLogRepository.save(authLog);

                log.debug("[{}] Token validated successfully for user: {}", systemName, username);
            } else {
                AuthenticationLog authLog = AuthenticationLog.builder()
                        .systemName(systemName)
                        .actionType("TOKEN_VALIDATION")
                        .status("FAILED")
                        .failureReason("INVALID_TOKEN")
                        .ipAddress(ipAddress)
                        .userAgent(userAgent)
                        .build();
                authLogRepository.save(authLog);

                log.warn("[{}] Invalid token validation attempt", systemName);
            }

            return isValid;
        } catch (Exception e) {
            log.error("[{}] Token validation error: {}", systemName, e.getMessage());

            AuthenticationLog authLog = AuthenticationLog.builder()
                    .systemName(systemName)
                    .actionType("TOKEN_VALIDATION")
                    .status("FAILED")
                    .errorMessage(e.getMessage())
                    .failureReason("VALIDATION_ERROR")
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .build();
            authLogRepository.save(authLog);

            return false;
        }
    }

    /**
     * Log user login
     */
    @Transactional
    public void logLogin(String systemName, String username, String email, boolean success,
                        String ipAddress, String userAgent, String failureReason) {
        AuthenticationLog authLog = AuthenticationLog.builder()
                .systemName(systemName)
                .username(username)
                .email(email)
                .actionType("LOGIN")
                .status(success ? "SUCCESS" : "FAILED")
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .failureReason(failureReason)
                .build();
        authLogRepository.save(authLog);

        auditLogService.logAction(systemName, "USER_LOGIN", username,
                "Login " + (success ? "successful" : "failed") + " from IP: " + ipAddress, null);

        log.info("[{}] Login {} for user: {}", systemName, success ? "success" : "failure", username);
    }

    /**
     * Log user logout
     */
    @Transactional
    public void logLogout(String systemName, String username, String ipAddress, String userAgent) {
        AuthenticationLog authLog = AuthenticationLog.builder()
                .systemName(systemName)
                .username(username)
                .actionType("LOGOUT")
                .status("SUCCESS")
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .build();
        authLogRepository.save(authLog);

        auditLogService.logAction(systemName, "USER_LOGOUT", username,
                "User logged out from IP: " + ipAddress, null);

        log.info("[{}] Logout for user: {}", systemName, username);
    }

    /**
     * Get authentication history for a user
     */
    public List<AuthenticationLog> getUserAuthHistory(String username) {
        return authLogRepository.findByUsernameOrderByTimestampDesc(username);
    }

    /**
     * Get recent failed login attempts
     */
    public List<AuthenticationLog> getRecentFailedAttempts(String username, int minutesBack) {
        LocalDateTime since = LocalDateTime.now().minusMinutes(minutesBack);
        return authLogRepository.findRecentFailedAttempts(username, since);
    }

    /**
     * Cleanup old authentication logs
     */
    @Transactional
    public void cleanupOldLogs(int retentionDays) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(retentionDays);
        authLogRepository.deleteByTimestampBefore(cutoffDate);
        log.info("Cleaned up authentication logs older than {} days", retentionDays);
    }
}
