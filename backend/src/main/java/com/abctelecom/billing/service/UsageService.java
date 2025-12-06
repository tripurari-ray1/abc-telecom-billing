package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.RecordUsageRequest;
import com.abctelecom.billing.dto.UsageRecordResponse;
import com.abctelecom.billing.entity.Service;
import com.abctelecom.billing.entity.UsageRecord;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.ServiceRepository;
import com.abctelecom.billing.repository.UsageRecordRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for usage record management operations.
 */
@Slf4j
@Component
public class UsageService {

    @Autowired
    private UsageRecordRepository usageRecordRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    /**
     * Record usage for a service.
     */
    @Transactional
    public UsageRecordResponse recordUsage(RecordUsageRequest request) {
        log.info("Recording usage for phone: {}", request.getPhoneNumber());

        Service service = serviceRepository.findByPhoneNumber(request.getPhoneNumber())
            .orElseThrow(() -> new ApplicationException("Service not found", "SERVICE_NOT_FOUND", 404));

        UsageRecord usageRecord = UsageRecord.builder()
            .service(service)
            .usageDate(LocalDate.now())
            .dataUsedMb(request.getDataUsedMb())
            .minutesUsed(request.getMinutesUsed())
            .smsSent(request.getSmsSent())
            .internationalMinutes(request.getInternationalMinutes())
            .roamingDataMb(request.getRoamingDataMb())
            .chargeAmount(calculateCharges(service, request))
            .build();

        usageRecord = usageRecordRepository.save(usageRecord);
        log.info("Usage recorded successfully for service: {}", service.getId());
        return convertToResponse(usageRecord);
    }

    /**
     * Get usage records for a service.
     */
    public List<UsageRecordResponse> getUsageByService(Long serviceId) {
        log.info("Fetching usage records for service: {}", serviceId);
        return usageRecordRepository.findByServiceId(serviceId).stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Get usage records within date range.
     */
    public List<UsageRecordResponse> getUsageByDateRange(Long serviceId, LocalDate startDate, LocalDate endDate) {
        log.info("Fetching usage records for service {} from {} to {}", serviceId, startDate, endDate);
        return usageRecordRepository.findByServiceIdAndDateRange(serviceId, startDate, endDate).stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Calculate charges for usage.
     */
    private BigDecimal calculateCharges(Service service, RecordUsageRequest request) {
        BigDecimal charges = BigDecimal.ZERO;

        // Base monthly charge
        charges = service.getMonthlyCharge();

        // Calculate overage charges (simplified calculation)
        if (request.getDataUsedMb() != null && service.getDataLimitGb() != null) {
            long dataLimitMb = service.getDataLimitGb() * 1024L;
            if (request.getDataUsedMb() > dataLimitMb) {
                long overageDataMb = request.getDataUsedMb() - dataLimitMb;
                charges = charges.add(BigDecimal.valueOf(overageDataMb * 0.10)); // $0.10 per MB overage
            }
        }

        return charges;
    }

    /**
     * Convert UsageRecord entity to UsageRecordResponse DTO.
     */
    private UsageRecordResponse convertToResponse(UsageRecord record) {
        return UsageRecordResponse.builder()
            .id(record.getId())
            .phoneNumber(record.getService().getPhoneNumber())
            .usageDate(record.getUsageDate().toString())
            .dataUsedMb(record.getDataUsedMb())
            .minutesUsed(record.getMinutesUsed())
            .smsSent(record.getSmsSent())
            .internationalMinutes(record.getInternationalMinutes())
            .roamingDataMb(record.getRoamingDataMb())
            .extraCharges(record.getExtraCharges())
            .chargeAmount(record.getChargeAmount())
            .build();
    }
}
