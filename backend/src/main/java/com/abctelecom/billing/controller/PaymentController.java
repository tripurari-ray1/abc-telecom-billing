package com.abctelecom.billing.controller;

import com.abctelecom.billing.dto.ApiResponse;
import com.abctelecom.billing.dto.CreatePaymentRequest;
import com.abctelecom.billing.dto.PaymentResponse;
import com.abctelecom.billing.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for payment management operations.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/payments")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    /**
     * Record a payment.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<PaymentResponse>> recordPayment(@RequestBody CreatePaymentRequest request) {
        log.info("Record payment request for account: {}", request.getAccountNumber());
        PaymentResponse response = paymentService.recordPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(response, "Payment recorded successfully"));
    }

    /**
     * Get payment by id.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentById(@PathVariable Long id) {
        log.info("Get payment request for id: {}", id);
        PaymentResponse response = paymentService.getPaymentById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Payment retrieved successfully"));
    }

    /**
     * Get payment by transaction id.
     */
    @GetMapping("/transaction/{transactionId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentByTransactionId(
            @PathVariable String transactionId) {
        log.info("Get payment request for transaction: {}", transactionId);
        PaymentResponse response = paymentService.getPaymentByTransactionId(transactionId);
        return ResponseEntity.ok(ApiResponse.success(response, "Payment retrieved successfully"));
    }

    /**
     * Get payments for a customer.
     */
    @GetMapping("/customer/{customerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getCustomerPayments(@PathVariable Long customerId) {
        log.info("Get payments request for customer: {}", customerId);
        List<PaymentResponse> responses = paymentService.getCustomerPayments(customerId);
        return ResponseEntity.ok(ApiResponse.success(responses, "Payments retrieved successfully"));
    }

    /**
     * Get completed payments for a customer.
     */
    @GetMapping("/customer/{customerId}/completed")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getCustomerCompletedPayments(
            @PathVariable Long customerId) {
        log.info("Get completed payments request for customer: {}", customerId);
        List<PaymentResponse> responses = paymentService.getCustomerCompletedPayments(customerId);
        return ResponseEntity.ok(ApiResponse.success(responses, "Completed payments retrieved successfully"));
    }

    /**
     * Process payment.
     */
    @PutMapping("/{id}/process")
    @PreAuthorize("hasAnyRole('ADMIN', 'FINANCE')")
    public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(@PathVariable Long id) {
        log.info("Process payment request for id: {}", id);
        PaymentResponse response = paymentService.processPayment(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Payment processed successfully"));
    }
}
