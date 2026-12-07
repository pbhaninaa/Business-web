package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.PaymentLog;
import com.townrise.centralservices.repositories.PaymentLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Centralized payment processing service for all TownRise SaaS systems.
 * All payment business logic resides here. SaaS systems only record outcomes.
 */
@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final PaymentLogRepository paymentLogRepository;
    private final AuditLogService auditLogService;

    @Value("${app.payment.provider:paystack}")
    private String paymentProvider;

    @Value("${app.payment.sandbox:true}")
    private boolean sandboxMode;

    @Value("${app.payment.api-key:}")
    private String paymentApiKey;

    @Value("${app.payment.merchant-id:}")
    private String merchantId;

    public PaymentService(PaymentLogRepository paymentLogRepository,
                         AuditLogService auditLogService) {
        this.paymentLogRepository = paymentLogRepository;
        this.auditLogService = auditLogService;
    }

    /**
     * Process payment transaction
     */
    @Transactional
    public PaymentLog processPayment(String systemName, BigDecimal amount, String currency,
                                    String paymentMethod, String userId, String userEmail,
                                    String paymentPurpose, String metadata, String ipAddress) {

        String transactionId = generateTransactionId();

        PaymentLog paymentLog = PaymentLog.builder()
                .systemName(systemName)
                .transactionId(transactionId)
                .amount(amount)
                .currency(currency)
                .paymentMethod(paymentMethod)
                .userId(userId)
                .userEmail(userEmail)
                .status("PENDING")
                .paymentPurpose(paymentPurpose)
                .metadata(metadata)
                .ipAddress(ipAddress)
                .build();

        try {
            // Log audit entry
            auditLogService.logPaymentRequest(systemName, userId, transactionId, amount.toString());

            // Process payment based on provider
            boolean success = processWithProvider(paymentLog);

            if (success) {
                paymentLog.setStatus("SUCCESS");
                paymentLog.setProcessedAt(LocalDateTime.now());
                log.info("[{}] Payment successful: {} {} for user {}", systemName, amount, currency, userEmail);
            } else {
                paymentLog.setStatus("FAILED");
                log.error("[{}] Payment failed: {} {} for user {}", systemName, amount, currency, userEmail);
            }

        } catch (Exception e) {
            paymentLog.setStatus("FAILED");
            paymentLog.setErrorMessage(e.getMessage());
            log.error("[{}] Payment processing error for transaction {}: {}",
                    systemName, transactionId, e.getMessage(), e);
        } finally {
            paymentLogRepository.save(paymentLog);
        }

        return paymentLog;
    }

    /**
     * Process payment with the configured provider
     */
    private boolean processWithProvider(PaymentLog paymentLog) {
        // In sandbox mode, simulate successful payment
        if (sandboxMode) {
            log.info("SANDBOX MODE: Simulating successful payment for transaction: {}",
                    paymentLog.getTransactionId());
            paymentLog.setGatewayTransactionId("SANDBOX_" + UUID.randomUUID().toString());
            paymentLog.setGatewayReference("REF_" + System.currentTimeMillis());
            paymentLog.setGatewayResponse("{\"status\":\"success\",\"mode\":\"sandbox\"}");
            return true;
        }

        // TODO: Implement real payment gateway integration
        // For now, we'll have a placeholder that can be extended
        switch (paymentProvider.toLowerCase()) {
            case "paystack":
                return processPaystackPayment(paymentLog);
            case "peach":
                return processPeachPayment(paymentLog);
            case "payfast":
                return processPayFastPayment(paymentLog);
            case "stripe":
                return processStripePayment(paymentLog);
            default:
                log.error("Unsupported payment provider: {}", paymentProvider);
                paymentLog.setErrorMessage("Unsupported payment provider: " + paymentProvider);
                return false;
        }
    }

    private boolean processPaystackPayment(PaymentLog paymentLog) {
        log.warn("Paystack checkout is handled by each product API. Central log only. Transaction: {}",
                paymentLog.getTransactionId());
        paymentLog.setErrorMessage("Paystack initialize lives on the product backends (PAYSTACK_SECRET_KEY)");
        return false;
    }

    /**
     * Process payment with Peach Payments (placeholder)
     */
    private boolean processPeachPayment(PaymentLog paymentLog) {
        log.warn("Peach Payments integration not yet implemented. Transaction: {}",
                paymentLog.getTransactionId());
        paymentLog.setErrorMessage("Peach Payments integration pending");
        return false;
    }

    /**
     * Process payment with PayFast (placeholder)
     */
    private boolean processPayFastPayment(PaymentLog paymentLog) {
        log.warn("PayFast integration not yet implemented. Transaction: {}",
                paymentLog.getTransactionId());
        paymentLog.setErrorMessage("PayFast integration pending");
        return false;
    }

    /**
     * Process payment with Stripe (placeholder)
     */
    private boolean processStripePayment(PaymentLog paymentLog) {
        log.warn("Stripe integration not yet implemented. Transaction: {}",
                paymentLog.getTransactionId());
        paymentLog.setErrorMessage("Stripe integration pending");
        return false;
    }

    /**
     * Refund a payment
     */
    @Transactional
    public PaymentLog refundPayment(String systemName, String transactionId, String reason) {
        PaymentLog originalPayment = paymentLogRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found: " + transactionId));

        if (!"SUCCESS".equals(originalPayment.getStatus())) {
            throw new RuntimeException("Cannot refund non-successful payment: " + transactionId);
        }

        String refundTransactionId = generateTransactionId();

        PaymentLog refundLog = PaymentLog.builder()
                .systemName(systemName)
                .transactionId(refundTransactionId)
                .amount(originalPayment.getAmount().negate())
                .currency(originalPayment.getCurrency())
                .paymentMethod(originalPayment.getPaymentMethod())
                .userId(originalPayment.getUserId())
                .userEmail(originalPayment.getUserEmail())
                .status("REFUNDED")
                .paymentPurpose("REFUND - " + reason)
                .metadata("Original transaction: " + transactionId)
                .processedAt(LocalDateTime.now())
                .build();

        paymentLogRepository.save(refundLog);

        auditLogService.logAction(systemName, "PAYMENT_REFUNDED", originalPayment.getUserId(),
                "Refund processed for transaction: " + transactionId, refundTransactionId);

        log.info("[{}] Refund processed for transaction {} (new transaction: {})",
                systemName, transactionId, refundTransactionId);

        return refundLog;
    }

    /**
     * Get payment by transaction ID
     */
    public PaymentLog getPayment(String transactionId) {
        return paymentLogRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found: " + transactionId));
    }

    /**
     * Get payment history for a system
     */
    public List<PaymentLog> getPaymentsBySystem(String systemName) {
        return paymentLogRepository.findBySystemNameOrderByTimestampDesc(systemName);
    }

    /**
     * Get payment history for a user
     */
    public List<PaymentLog> getPaymentsByUser(String userEmail) {
        return paymentLogRepository.findByUserEmailOrderByTimestampDesc(userEmail);
    }

    /**
     * Generate unique transaction ID
     */
    private String generateTransactionId() {
        return "TXN_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /**
     * Cleanup old payment logs
     */
    @Transactional
    public void cleanupOldLogs(int retentionDays) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(retentionDays);
        paymentLogRepository.deleteByTimestampBefore(cutoffDate);
        log.info("Cleaned up payment logs older than {} days", retentionDays);
    }
}
