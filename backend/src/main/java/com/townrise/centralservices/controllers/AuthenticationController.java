package com.townrise.centralservices.controllers;

import com.townrise.centralservices.dto.*;
import com.townrise.centralservices.security.JwtUtil;
import com.townrise.centralservices.services.AuthenticationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthenticationController {

    private static final Logger log = LoggerFactory.getLogger(AuthenticationController.class);

    private final AuthenticationService authenticationService;
    private final JwtUtil jwtUtil;

    public AuthenticationController(AuthenticationService authenticationService, JwtUtil jwtUtil) {
        this.authenticationService = authenticationService;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Generate authentication token
     */
    @PostMapping("/generate-token")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> generateToken(
            @Valid @RequestBody AuthenticationRequest request,
            HttpServletRequest httpRequest) {

        try {
            String ipAddress = getClientIpAddress(httpRequest);
            String userAgent = httpRequest.getHeader("User-Agent");

            String token = authenticationService.generateToken(
                    request.getSystemName(),
                    request.getUsername(),
                    request.getUserId(),
                    request.getEmail(),
                    request.getRoles(),
                    ipAddress,
                    userAgent
            );

            Date expirationDate = jwtUtil.getExpirationDate(token).orElse(null);
            LocalDateTime expiresAt = expirationDate != null ?
                    LocalDateTime.ofInstant(expirationDate.toInstant(), ZoneId.systemDefault()) : null;

            AuthenticationResponse response = AuthenticationResponse.builder()
                    .success(true)
                    .token(token)
                    .username(request.getUsername())
                    .system(request.getSystemName())
                    .expiresAt(expiresAt)
                    .message("Token generated successfully")
                    .build();

            return ResponseEntity.ok(ApiResponse.success(response));

        } catch (Exception e) {
            log.error("Error generating token: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to generate token: " + e.getMessage()));
        }
    }

    /**
     * Validate authentication token
     */
    @PostMapping("/validate-token")
    public ResponseEntity<ApiResponse<TokenValidationResponse>> validateToken(
            @Valid @RequestBody TokenValidationRequest request,
            HttpServletRequest httpRequest) {

        try {
            String ipAddress = getClientIpAddress(httpRequest);
            String userAgent = httpRequest.getHeader("User-Agent");

            boolean isValid = authenticationService.validateToken(
                    request.getSystemName(),
                    request.getToken(),
                    ipAddress,
                    userAgent
            );

            if (isValid) {
                String username = jwtUtil.extractUsername(request.getToken());
                String userId = jwtUtil.extractUserId(request.getToken()).orElse(null);
                String email = jwtUtil.extractEmail(request.getToken()).orElse(null);
                List<String> roles = jwtUtil.extractRoles(request.getToken());
                String system = jwtUtil.extractSystem(request.getToken()).orElse(null);

                TokenValidationResponse response = TokenValidationResponse.builder()
                        .valid(true)
                        .username(username)
                        .userId(userId)
                        .email(email)
                        .roles(roles)
                        .system(system)
                        .message("Token is valid")
                        .build();

                return ResponseEntity.ok(ApiResponse.success(response));
            } else {
                TokenValidationResponse response = TokenValidationResponse.builder()
                        .valid(false)
                        .message("Token is invalid or expired")
                        .build();

                return ResponseEntity.ok(ApiResponse.success(response));
            }

        } catch (Exception e) {
            log.error("Error validating token: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to validate token: " + e.getMessage()));
        }
    }

    /**
     * Log user login
     */
    @PostMapping("/log-login")
    public ResponseEntity<ApiResponse<String>> logLogin(
            @RequestParam String systemName,
            @RequestParam String username,
            @RequestParam(required = false) String email,
            @RequestParam boolean success,
            @RequestParam(required = false) String failureReason,
            HttpServletRequest httpRequest) {

        try {
            String ipAddress = getClientIpAddress(httpRequest);
            String userAgent = httpRequest.getHeader("User-Agent");

            authenticationService.logLogin(systemName, username, email, success, ipAddress, userAgent, failureReason);

            return ResponseEntity.ok(ApiResponse.success("Login logged successfully"));

        } catch (Exception e) {
            log.error("Error logging login: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to log login: " + e.getMessage()));
        }
    }

    /**
     * Log user logout
     */
    @PostMapping("/log-logout")
    public ResponseEntity<ApiResponse<String>> logLogout(
            @RequestParam String systemName,
            @RequestParam String username,
            HttpServletRequest httpRequest) {

        try {
            String ipAddress = getClientIpAddress(httpRequest);
            String userAgent = httpRequest.getHeader("User-Agent");

            authenticationService.logLogout(systemName, username, ipAddress, userAgent);

            return ResponseEntity.ok(ApiResponse.success("Logout logged successfully"));

        } catch (Exception e) {
            log.error("Error logging logout: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to log logout: " + e.getMessage()));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("Authentication service is running"));
    }

    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
