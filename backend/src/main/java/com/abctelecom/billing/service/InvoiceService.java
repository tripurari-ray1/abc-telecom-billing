package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.InvoiceResponse;
import com.abctelecom.billing.entity.Customer;
import com.abctelecom.billing.entity.Invoice;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.CustomerRepository;
import com.abctelecom.billing.repository.InvoiceRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service for invoice management operations.
 */
@Slf4j
@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * Create invoice for a customer.
     */
    @Transactional
    public InvoiceResponse createInvoice(Long customerId, BigDecimal subtotal, BigDecimal taxAmount, BigDecimal discountAmount) {
        log.info("Creating invoice for customer: {}", customerId);

        Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new ApplicationException("Customer not found", "CUSTOMER_NOT_FOUND", 404));

        String invoiceNumber = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        LocalDate invoiceDate = LocalDate.now();
        LocalDate billingPeriodStart = invoiceDate.minusMonths(1).withDayOfMonth(1);
        LocalDate billingPeriodEnd = invoiceDate.withDayOfMonth(1).minusDays(1);
        LocalDate dueDate = invoiceDate.plusDays(30);

        BigDecimal totalAmount = subtotal.add(taxAmount).subtract(discountAmount != null ? discountAmount : BigDecimal.ZERO);

        Invoice invoice = Invoice.builder()
            .invoiceNumber(invoiceNumber)
            .customer(customer)
            .invoiceDate(invoiceDate)
            .billingPeriodStart(billingPeriodStart)
            .billingPeriodEnd(billingPeriodEnd)
            .dueDate(dueDate)
            .subtotal(subtotal)
            .taxAmount(taxAmount)
            .discountAmount(discountAmount)
            .totalAmount(totalAmount)
            .paidAmount(BigDecimal.ZERO)
            .status(Invoice.InvoiceStatus.ISSUED)
            .paymentStatus(Invoice.PaymentStatus.UNPAID)
            .build();

        invoice = invoiceRepository.save(invoice);
        log.info("Invoice created successfully: {}", invoice.getId());
        return convertToResponse(invoice);
    }

    /**
     * Get invoice by id.
     */
    public InvoiceResponse getInvoiceById(Long id) {
        log.info("Fetching invoice with id: {}", id);
        Invoice invoice = invoiceRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("Invoice not found", "INVOICE_NOT_FOUND", 404));
        return convertToResponse(invoice);
    }

    /**
     * Get invoice by invoice number.
     */
    public InvoiceResponse getInvoiceByNumber(String invoiceNumber) {
        log.info("Fetching invoice: {}", invoiceNumber);
        Invoice invoice = invoiceRepository.findByInvoiceNumber(invoiceNumber)
            .orElseThrow(() -> new ApplicationException("Invoice not found", "INVOICE_NOT_FOUND", 404));
        return convertToResponse(invoice);
    }

    /**
     * Get invoices for a customer.
     */
    public List<InvoiceResponse> getCustomerInvoices(Long customerId) {
        log.info("Fetching invoices for customer: {}", customerId);
        return invoiceRepository.findByCustomerId(customerId).stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Get overdue invoices.
     */
    public List<InvoiceResponse> getOverdueInvoices() {
        log.info("Fetching overdue invoices");
        return invoiceRepository.findOverdueInvoices().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Convert Invoice entity to InvoiceResponse DTO.
     */
    private InvoiceResponse convertToResponse(Invoice invoice) {
        return InvoiceResponse.builder()
            .id(invoice.getId())
            .invoiceNumber(invoice.getInvoiceNumber())
            .accountNumber(invoice.getCustomer().getAccountNumber())
            .invoiceDate(invoice.getInvoiceDate().toString())
            .billingPeriodStart(invoice.getBillingPeriodStart().toString())
            .billingPeriodEnd(invoice.getBillingPeriodEnd().toString())
            .dueDate(invoice.getDueDate().toString())
            .subtotal(invoice.getSubtotal())
            .taxAmount(invoice.getTaxAmount())
            .discountAmount(invoice.getDiscountAmount())
            .totalAmount(invoice.getTotalAmount())
            .paidAmount(invoice.getPaidAmount())
            .status(invoice.getStatus().name())
            .paymentStatus(invoice.getPaymentStatus().name())
            .description(invoice.getDescription())
            .build();
    }
}
