package com.abctelecom.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for creating/recording payments.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePaymentRequest {
    private String accountNumber;
    private BigDecimal paymentAmount;
    private String paymentMethod;
    private String referenceNumber;
    private String paymentGateway;
    private String remarks;
}
