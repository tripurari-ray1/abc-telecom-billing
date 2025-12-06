package com.abctelecom.billing.controller;

import com.abctelecom.billing.dto.ApiResponse;
import com.abctelecom.billing.dto.CreateCustomerRequest;
import com.abctelecom.billing.dto.CustomerResponse;
import com.abctelecom.billing.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for customer management operations.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/customers")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    /**
     * Create a new customer.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(
            @RequestBody CreateCustomerRequest request,
            @RequestParam Long userId) {
        log.info("Create customer request for user: {}", userId);
        CustomerResponse response = customerService.createCustomer(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success(response, "Customer created successfully"));
    }

    /**
     * Get customer by id.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable Long id) {
        log.info("Get customer request for id: {}", id);
        CustomerResponse response = customerService.getCustomerById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Customer retrieved successfully"));
    }

    /**
     * Get customer by account number.
     */
    @GetMapping("/account/{accountNumber}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerByAccountNumber(
            @PathVariable String accountNumber) {
        log.info("Get customer request for account: {}", accountNumber);
        CustomerResponse response = customerService.getCustomerByAccountNumber(accountNumber);
        return ResponseEntity.ok(ApiResponse.success(response, "Customer retrieved successfully"));
    }

    /**
     * Get all customers.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FINANCE', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {
        log.info("Get all customers request");
        List<CustomerResponse> responses = customerService.getAllCustomers();
        return ResponseEntity.ok(ApiResponse.success(responses, "Customers retrieved successfully"));
    }

    /**
     * Update customer.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(
            @PathVariable Long id,
            @RequestBody CreateCustomerRequest request) {
        log.info("Update customer request for id: {}", id);
        CustomerResponse response = customerService.updateCustomer(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Customer updated successfully"));
    }

    /**
     * Get customer by user id.
     */
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'CUSTOMER_SERVICE')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerByUserId(@PathVariable Long userId) {
        log.info("Get customer request for user: {}", userId);
        CustomerResponse response = customerService.getCustomerByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(response, "Customer retrieved successfully"));
    }
}
