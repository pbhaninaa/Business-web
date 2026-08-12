package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.EmailLog;
import com.townrise.centralservices.repositories.EmailLogRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Centralized email service using SendGrid for all TownRise SaaS systems.
 * All email business logic resides here. SaaS systems only record outcomes.
 */
@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;
    private final EmailLogRepository emailLogRepository;
    private final AuditLogService auditLogService;

    @Value("${SENDGRID_API_KEY:${spring.mail.password:}}")
    private String sendGridApiKey;

    @Value("${app.mail.sendgrid.force-web-api:false}")
    private boolean forceSendGridWebApi;

    @Value("${app.mail.from}")
    private String defaultFromAddress;

    public EmailService(JavaMailSender mailSender,
                        EmailLogRepository emailLogRepository,
                        AuditLogService auditLogService) {
        this.mailSender = mailSender;
        this.emailLogRepository = emailLogRepository;
        this.auditLogService = auditLogService;
    }

    /**
     * Send email with full logging
     */
    @Async
    public EmailLog sendEmail(String systemName, String toEmail, String subject, String body, boolean isHtml, String purpose) {
        EmailLog emailLog = EmailLog.builder()
                .systemName(systemName)
                .toEmail(toEmail)
                .fromEmail(defaultFromAddress)
                .subject(subject)
                .body(body)
                .isHtml(isHtml)
                .emailPurpose(purpose)
                .status("PENDING")
                .build();

        try {
            // Log audit entry
            auditLogService.logEmailRequest(systemName, toEmail, subject);

            // Try sending via SendGrid Web API first if forced or SMTP fails
            if (forceSendGridWebApi) {
                if (sendViaSendGridWebApi(toEmail, defaultFromAddress, subject, body, isHtml, emailLog)) {
                    emailLog.setStatus("SUCCESS");
                    emailLog.setSentAt(LocalDateTime.now());
                    log.info("[{}] Email sent successfully via SendGrid Web API to {}", systemName, toEmail);
                } else {
                    emailLog.setStatus("FAILED");
                    emailLog.setErrorMessage("SendGrid Web API failed");
                    log.error("[{}] Failed to send email via SendGrid Web API to {}", systemName, toEmail);
                }
            } else {
                // Try SMTP first
                try {
                    sendViaSmtp(toEmail, defaultFromAddress, subject, body, isHtml);
                    emailLog.setStatus("SUCCESS");
                    emailLog.setSentAt(LocalDateTime.now());
                    log.info("[{}] Email sent successfully via SMTP to {}", systemName, toEmail);
                } catch (Exception smtpEx) {
                    log.warn("[{}] SMTP failed, trying SendGrid Web API fallback: {}", systemName, smtpEx.getMessage());
                    // Fallback to SendGrid Web API
                    if (sendViaSendGridWebApi(toEmail, defaultFromAddress, subject, body, isHtml, emailLog)) {
                        emailLog.setStatus("SUCCESS");
                        emailLog.setSentAt(LocalDateTime.now());
                        log.info("[{}] Email sent successfully via SendGrid Web API (fallback) to {}", systemName, toEmail);
                    } else {
                        emailLog.setStatus("FAILED");
                        emailLog.setErrorMessage("Both SMTP and SendGrid Web API failed: " + smtpEx.getMessage());
                        log.error("[{}] Both SMTP and SendGrid Web API failed for {}", systemName, toEmail);
                    }
                }
            }
        } catch (Exception e) {
            emailLog.setStatus("FAILED");
            emailLog.setErrorMessage(e.getMessage());
            log.error("[{}] Unexpected error sending email to {}: {}", systemName, toEmail, e.getMessage(), e);
        } finally {
            emailLogRepository.save(emailLog);
        }

        return emailLog;
    }

    /**
     * Send email via SMTP
     */
    private void sendViaSmtp(String to, String from, String subject, String body, boolean isHtml) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");

        helper.setTo(to);
        helper.setFrom(from);
        helper.setSubject(subject);
        helper.setText(body, isHtml);

        mailSender.send(message);
    }

    /**
     * Send email via SendGrid Web API v3
     */
    private boolean sendViaSendGridWebApi(String toEmail, String fromAddress, String subject, String body, boolean isHtml, EmailLog emailLog) {
        String key = sendGridApiKey != null ? sendGridApiKey.trim() : "";
        if (key.isBlank()) {
            log.error("SendGrid API key is not configured");
            return false;
        }

        String from = fromAddress != null ? fromAddress.trim() : "";
        if (from.isBlank()) {
            log.error("From address is blank");
            return false;
        }

        String to = toEmail != null ? toEmail.trim() : "";
        if (to.isBlank()) {
            log.error("To address is blank");
            return false;
        }

        String contentType = isHtml ? "text/html" : "text/plain";
        String payload = "{"
                + "\"personalizations\":[{\"to\":[{\"email\":" + jsonString(to) + "}]}],"
                + "\"from\":{\"email\":" + jsonString(from) + "},"
                + "\"subject\":" + jsonString(subject != null ? subject : "") + ","
                + "\"content\":[{\"type\":" + jsonString(contentType) + ",\"value\":" + jsonString(body != null ? body : "") + "}]"
                + "}";

        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(10))
                    .build();
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.sendgrid.com/v3/mail/send"))
                    .timeout(Duration.ofSeconds(20))
                    .header("Authorization", "Bearer " + key)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload, StandardCharsets.UTF_8))
                    .build();
            HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            int status = resp.statusCode();

            if (status >= 200 && status < 300) {
                // Extract SendGrid message ID from headers if available
                String messageId = resp.headers().firstValue("X-Message-Id").orElse(null);
                if (messageId != null) {
                    emailLog.setSendgridMessageId(messageId);
                }
                return true;
            }

            log.error("SendGrid Web API send failed (status={}): {}", status, resp.body());
            emailLog.setErrorMessage("SendGrid API error: " + status + " - " + resp.body());
            return false;
        } catch (Exception ex) {
            log.error("SendGrid Web API send failed: {}", ex.getMessage(), ex);
            emailLog.setErrorMessage("SendGrid API exception: " + ex.getMessage());
            return false;
        }
    }

    /**
     * JSON string escaping helper
     */
    private static String jsonString(String raw) {
        String s = raw != null ? raw : "";
        StringBuilder sb = new StringBuilder();
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b"); break;
                case '\f': sb.append("\\f"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        sb.append('"');
        return sb.toString();
    }
}
