package com.abctelecom.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for payment response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {
    private Long id;
    private String transactionId;
    private String accountNumber;
    private BigDecimal paymentAmount;
    private String paymentDate;
    private String paymentMethod;
    private String status;
    private String referenceNumber;
    private String paymentGateway;
    private String remarks;
}
