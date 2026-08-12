package com.townrise.centralservices.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {

    private boolean success;
    private String transactionId;
    private BigDecimal amount;
    private String currency;
    private String status;
    private String gatewayTransactionId;
    private String gatewayReference;
    private String message;
    private LocalDateTime timestamp;
}
