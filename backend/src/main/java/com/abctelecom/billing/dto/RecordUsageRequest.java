package com.abctelecom.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for recording usage.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecordUsageRequest {
    private String phoneNumber;
    private Long dataUsedMb;
    private Long minutesUsed;
    private Long smsSent;
    private Long internationalMinutes;
    private Long roamingDataMb;
}
