package com.abctelecom.billing.controller;

import com.abctelecom.billing.dto.ApiResponse;
import com.abctelecom.billing.dto.RecordUsageRequest;
import com.abctelecom.billing.dto.UsageRecordResponse;
import com.abctelecom.billing.service.UsageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller for usage record management operations.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/usage")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UsageController {

    @Autowired
    private UsageService usageService;

    /**
     * Record usage for a service.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<UsageRecordResponse>> recordUsage(@RequestBody RecordUsageRequest request) {
        log.info("Record usage request for phone: {}", request.getPhoneNumber());
        UsageRecordResponse response = usageService.recordUsage(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(response, "Usage recorded successfully"));
    }

    /**
     * Get usage records for a service.
     */
    @GetMapping("/service/{serviceId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<List<UsageRecordResponse>>> getUsageByService(@PathVariable Long serviceId) {
        log.info("Get usage request for service: {}", serviceId);
        List<UsageRecordResponse> responses = usageService.getUsageByService(serviceId);
        return ResponseEntity.ok(ApiResponse.success(responses, "Usage records retrieved successfully"));
    }

    /**
     * Get usage records within date range.
     */
    @GetMapping("/service/{serviceId}/range")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<List<UsageRecordResponse>>> getUsageByDateRange(
            @PathVariable Long serviceId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        log.info("Get usage request for service {} from {} to {}", serviceId, startDate, endDate);
        List<UsageRecordResponse> responses = usageService.getUsageByDateRange(serviceId, startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success(responses, "Usage records retrieved successfully"));
    }
}
