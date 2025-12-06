package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.CreatePaymentRequest;
import com.abctelecom.billing.dto.PaymentResponse;
import com.abctelecom.billing.entity.Customer;
import com.abctelecom.billing.entity.Invoice;
import com.abctelecom.billing.entity.Payment;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.CustomerRepository;
import com.abctelecom.billing.repository.InvoiceRepository;
import com.abctelecom.billing.repository.PaymentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service for payment management operations.
 */
@Slf4j
@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    /**
     * Record a payment.
     */
    @Transactional
    public PaymentResponse recordPayment(CreatePaymentRequest request) {
        log.info("Recording payment for account: {}", request.getAccountNumber());

        Customer customer = customerRepository.findByAccountNumber(request.getAccountNumber())
            .orElseThrow(() -> new ApplicationException("Customer not found", "CUSTOMER_NOT_FOUND", 404));

        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();

        Payment payment = Payment.builder()
            .transactionId(transactionId)
            .customer(customer)
            .paymentAmount(request.getPaymentAmount())
            .paymentDate(LocalDateTime.now())
            .paymentMethod(Payment.PaymentMethod.valueOf(request.getPaymentMethod()))
            .status(Payment.PaymentStatus.PENDING)
            .referenceNumber(request.getReferenceNumber())
            .paymentGateway(request.getPaymentGateway())
            .remarks(request.getRemarks())
            .build();

        payment = paymentRepository.save(payment);
        log.info("Payment recorded successfully: {}", payment.getId());
        return convertToResponse(payment);
    }

    /**
     * Process payment (mark as completed).
     */
    @Transactional
    public PaymentResponse processPayment(Long paymentId) {
        log.info("Processing payment: {}", paymentId);

        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new ApplicationException("Payment not found", "PAYMENT_NOT_FOUND", 404));

        payment.setStatus(Payment.PaymentStatus.COMPLETED);
        payment = paymentRepository.save(payment);

        log.info("Payment processed successfully: {}", paymentId);
        return convertToResponse(payment);
    }

    /**
     * Get payment by id.
     */
    public PaymentResponse getPaymentById(Long id) {
        log.info("Fetching payment with id: {}", id);
        Payment payment = paymentRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("Payment not found", "PAYMENT_NOT_FOUND", 404));
        return convertToResponse(payment);
    }

    /**
     * Get payment by transaction id.
     */
    public PaymentResponse getPaymentByTransactionId(String transactionId) {
        log.info("Fetching payment: {}", transactionId);
        Payment payment = paymentRepository.findByTransactionId(transactionId)
            .orElseThrow(() -> new ApplicationException("Payment not found", "PAYMENT_NOT_FOUND", 404));
        return convertToResponse(payment);
    }

    /**
     * Get payments for a customer.
     */
    public List<PaymentResponse> getCustomerPayments(Long customerId) {
        log.info("Fetching payments for customer: {}", customerId);
        return paymentRepository.findByCustomerId(customerId).stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Get completed payments for a customer.
     */
    public List<PaymentResponse> getCustomerCompletedPayments(Long customerId) {
        log.info("Fetching completed payments for customer: {}", customerId);
        return paymentRepository.findCompletedPaymentsByCustomerId(customerId).stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Convert Payment entity to PaymentResponse DTO.
     */
    private PaymentResponse convertToResponse(Payment payment) {
        return PaymentResponse.builder()
            .id(payment.getId())
            .transactionId(payment.getTransactionId())
            .accountNumber(payment.getCustomer().getAccountNumber())
            .paymentAmount(payment.getPaymentAmount())
            .paymentDate(payment.getPaymentDate().toString())
            .paymentMethod(payment.getPaymentMethod().name())
            .status(payment.getStatus().name())
            .referenceNumber(payment.getReferenceNumber())
            .paymentGateway(payment.getPaymentGateway())
            .remarks(payment.getRemarks())
            .build();
    }
}
