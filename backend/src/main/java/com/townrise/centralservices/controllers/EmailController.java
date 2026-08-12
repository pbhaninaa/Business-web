package com.townrise.centralservices.controllers;

import com.townrise.centralservices.dto.ApiResponse;
import com.townrise.centralservices.dto.EmailRequest;
import com.townrise.centralservices.dto.EmailResponse;
import com.townrise.centralservices.entities.EmailLog;
import com.townrise.centralservices.services.EmailService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class EmailController {

    private static final Logger log = LoggerFactory.getLogger(EmailController.class);

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Send email
     */
    @PostMapping("/send")
    public ResponseEntity<ApiResponse<EmailResponse>> sendEmail(@Valid @RequestBody EmailRequest request) {

        try {
            log.info("[{}] Received email request to: {}", request.getSystemName(), request.getToEmail());

            EmailLog emailLog = emailService.sendEmail(
                    request.getSystemName(),
                    request.getToEmail(),
                    request.getSubject(),
                    request.getBody(),
                    request.isHtml(),
                    request.getPurpose()
            );

            EmailResponse response = EmailResponse.builder()
                    .success("SUCCESS".equals(emailLog.getStatus()))
                    .emailLogId(emailLog.getId())
                    .sendgridMessageId(emailLog.getSendgridMessageId())
                    .status(emailLog.getStatus())
                    .timestamp(emailLog.getTimestamp())
                    .message(emailLog.getErrorMessage() != null ? emailLog.getErrorMessage() : "Email sent successfully")
                    .build();

            return ResponseEntity.ok(ApiResponse.success(response));

        } catch (Exception e) {
            log.error("[{}] Error sending email to {}: {}",
                    request.getSystemName(), request.getToEmail(), e.getMessage(), e);

            EmailResponse response = EmailResponse.builder()
                    .success(false)
                    .message("Failed to send email: " + e.getMessage())
                    .build();

            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to send email: " + e.getMessage()));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("Email service is running"));
    }
}
