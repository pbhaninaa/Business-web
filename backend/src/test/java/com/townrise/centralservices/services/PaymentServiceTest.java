package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.PaymentLog;
import com.townrise.centralservices.repositories.PaymentLogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentLogRepository paymentLogRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private PaymentService paymentService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(paymentService, "paymentProvider", "paystack");
        ReflectionTestUtils.setField(paymentService, "sandboxMode", true);
        ReflectionTestUtils.setField(paymentService, "paymentApiKey", "test-key");
        ReflectionTestUtils.setField(paymentService, "merchantId", "test-merchant");

        when(paymentLogRepository.save(any(PaymentLog.class)))
                .thenAnswer(invocation -> {
                    PaymentLog log = invocation.getArgument(0);
                    log.setId(1L);
                    return log;
                });
    }

    @Test
    void testProcessPayment_Success_Sandbox() {
        String systemName = "MARKETPLACE";
        BigDecimal amount = new BigDecimal("100.00");
        String currency = "ZAR";
        String paymentMethod = "CARD";
        String userId = "user123";
        String userEmail = "test@example.com";
        String purpose = "ORDER_PAYMENT";
        String metadata = "{\"orderId\": \"ORD123\"}";
        String ipAddress = "127.0.0.1";

        PaymentLog result = paymentService.processPayment(
                systemName, amount, currency, paymentMethod, userId, userEmail, purpose, metadata, ipAddress
        );

        assertNotNull(result);
        assertNotNull(result.getTransactionId());
        assertEquals("SUCCESS", result.getStatus());
        assertEquals(amount, result.getAmount());
        assertEquals(currency, result.getCurrency());
        assertNotNull(result.getGatewayTransactionId());

        verify(paymentLogRepository, times(1)).save(any(PaymentLog.class));
        verify(auditLogService, times(1)).logPaymentRequest(anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testProcessPayment_ValidatesAmount() {
        String systemName = "WHEEL_HUB";
        BigDecimal amount = new BigDecimal("50.00");
        String currency = "ZAR";

        PaymentLog result = paymentService.processPayment(
                systemName, amount, currency, "CARD", "user1", "user@test.com", "TEST", null, "127.0.0.1"
        );

        assertNotNull(result);
        assertEquals(amount, result.getAmount());
    }
}
