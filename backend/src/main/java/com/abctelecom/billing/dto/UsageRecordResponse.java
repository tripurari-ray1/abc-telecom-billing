package com.abctelecom.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for usage record response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsageRecordResponse {
    private Long id;
    private String phoneNumber;
    private String usageDate;
    private Long dataUsedMb;
    private Long minutesUsed;
    private Long smsSent;
    private Long internationalMinutes;
    private Long roamingDataMb;
    private BigDecimal extraCharges;
    private BigDecimal chargeAmount;
}
