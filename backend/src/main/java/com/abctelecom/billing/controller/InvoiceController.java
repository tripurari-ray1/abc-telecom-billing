package com.abctelecom.billing.controller;

import com.abctelecom.billing.dto.ApiResponse;
import com.abctelecom.billing.dto.InvoiceResponse;
import com.abctelecom.billing.service.InvoiceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for invoice management operations.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/invoices")
@CrossOrigin(origins = "*", maxAge = 3600)
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    /**
     * Get invoice by id.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<InvoiceResponse>> getInvoiceById(@PathVariable Long id) {
        log.info("Get invoice request for id: {}", id);
        InvoiceResponse response = invoiceService.getInvoiceById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Invoice retrieved successfully"));
    }

    /**
     * Get invoice by invoice number.
     */
    @GetMapping("/number/{invoiceNumber}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<InvoiceResponse>> getInvoiceByNumber(@PathVariable String invoiceNumber) {
        log.info("Get invoice request for: {}", invoiceNumber);
        InvoiceResponse response = invoiceService.getInvoiceByNumber(invoiceNumber);
        return ResponseEntity.ok(ApiResponse.success(response, "Invoice retrieved successfully"));
    }

    /**
     * Get invoices for a customer.
     */
    @GetMapping("/customer/{customerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER', 'FINANCE')")
    public ResponseEntity<ApiResponse<List<InvoiceResponse>>> getCustomerInvoices(@PathVariable Long customerId) {
        log.info("Get invoices request for customer: {}", customerId);
        List<InvoiceResponse> responses = invoiceService.getCustomerInvoices(customerId);
        return ResponseEntity.ok(ApiResponse.success(responses, "Invoices retrieved successfully"));
    }

    /**
     * Get overdue invoices.
     */
    @GetMapping("/overdue")
    @PreAuthorize("hasAnyRole('ADMIN', 'FINANCE')")
    public ResponseEntity<ApiResponse<List<InvoiceResponse>>> getOverdueInvoices() {
        log.info("Get overdue invoices request");
        List<InvoiceResponse> responses = invoiceService.getOverdueInvoices();
        return ResponseEntity.ok(ApiResponse.success(responses, "Overdue invoices retrieved successfully"));
    }
}
