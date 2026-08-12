package com.townrise.centralservices.controllers;

import com.townrise.centralservices.dto.ApiResponse;
import com.townrise.centralservices.dto.PaymentRequest;
import com.townrise.centralservices.dto.PaymentResponse;
import com.townrise.centralservices.entities.PaymentLog;
import com.townrise.centralservices.services.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * Process payment
     */
    @PostMapping("/process")
    public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(
            @Valid @RequestBody PaymentRequest request,
            HttpServletRequest httpRequest) {

        try {
            String ipAddress = getClientIpAddress(httpRequest);

            log.info("[{}] Processing payment: {} {} for user {}",
                    request.getSystemName(), request.getAmount(), request.getCurrency(), request.getUserEmail());

            PaymentLog paymentLog = paymentService.processPayment(
                    request.getSystemName(),
                    request.getAmount(),
                    request.getCurrency(),
                    request.getPaymentMethod(),
                    request.getUserId(),
                    request.getUserEmail(),
                    request.getPaymentPurpose(),
                    request.getMetadata(),
                    ipAddress
            );

            PaymentResponse response = PaymentResponse.builder()
                    .success("SUCCESS".equals(paymentLog.getStatus()))
                    .transactionId(paymentLog.getTransactionId())
                    .amount(paymentLog.getAmount())
                    .currency(paymentLog.getCurrency())
                    .status(paymentLog.getStatus())
                    .gatewayTransactionId(paymentLog.getGatewayTransactionId())
                    .gatewayReference(paymentLog.getGatewayReference())
                    .timestamp(paymentLog.getTimestamp())
                    .message(paymentLog.getErrorMessage() != null ? paymentLog.getErrorMessage() : "Payment processed successfully")
                    .build();

            return ResponseEntity.ok(ApiResponse.success(response));

        } catch (Exception e) {
            log.error("[{}] Error processing payment: {}", request.getSystemName(), e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to process payment: " + e.getMessage()));
        }
    }

    /**
     * Get payment by transaction ID
     */
    @GetMapping("/{transactionId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPayment(@PathVariable String transactionId) {
        try {
            PaymentLog paymentLog = paymentService.getPayment(transactionId);

            PaymentResponse response = PaymentResponse.builder()
                    .success("SUCCESS".equals(paymentLog.getStatus()))
                    .transactionId(paymentLog.getTransactionId())
                    .amount(paymentLog.getAmount())
                    .currency(paymentLog.getCurrency())
                    .status(paymentLog.getStatus())
                    .gatewayTransactionId(paymentLog.getGatewayTransactionId())
                    .gatewayReference(paymentLog.getGatewayReference())
                    .timestamp(paymentLog.getTimestamp())
                    .build();

            return ResponseEntity.ok(ApiResponse.success(response));

        } catch (Exception e) {
            log.error("Error fetching payment {}: {}", transactionId, e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Payment not found: " + e.getMessage()));
        }
    }

    /**
     * Get payment history for a system
     */
    @GetMapping("/system/{systemName}")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getPaymentsBySystem(@PathVariable String systemName) {
        try {
            List<PaymentLog> payments = paymentService.getPaymentsBySystem(systemName);

            List<PaymentResponse> responses = payments.stream()
                    .map(p -> PaymentResponse.builder()
                            .success("SUCCESS".equals(p.getStatus()))
                            .transactionId(p.getTransactionId())
                            .amount(p.getAmount())
                            .currency(p.getCurrency())
                            .status(p.getStatus())
                            .timestamp(p.getTimestamp())
                            .build())
                    .collect(Collectors.toList());

            return ResponseEntity.ok(ApiResponse.success(responses));

        } catch (Exception e) {
            log.error("Error fetching payments for system {}: {}", systemName, e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch payments: " + e.getMessage()));
        }
    }

    /**
     * Refund payment
     */
    @PostMapping("/refund/{transactionId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> refundPayment(
            @PathVariable String transactionId,
            @RequestParam String systemName,
            @RequestParam String reason) {

        try {
            log.info("[{}] Processing refund for transaction: {}", systemName, transactionId);

            PaymentLog refundLog = paymentService.refundPayment(systemName, transactionId, reason);

            PaymentResponse response = PaymentResponse.builder()
                    .success(true)
                    .transactionId(refundLog.getTransactionId())
                    .amount(refundLog.getAmount())
                    .currency(refundLog.getCurrency())
                    .status(refundLog.getStatus())
                    .timestamp(refundLog.getTimestamp())
                    .message("Refund processed successfully")
                    .build();

            return ResponseEntity.ok(ApiResponse.success(response));

        } catch (Exception e) {
            log.error("[{}] Error processing refund for {}: {}", systemName, transactionId, e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to process refund: " + e.getMessage()));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("Payment service is running"));
    }

    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
