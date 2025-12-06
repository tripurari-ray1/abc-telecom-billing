package com.abctelecom.billing.repository;

import com.abctelecom.billing.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Payment entity.
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    /**
     * Find payment by transaction id.
     */
    Optional<Payment> findByTransactionId(String transactionId);

    /**
     * Find payments by customer id.
     */
    List<Payment> findByCustomerId(Long customerId);

    /**
     * Find payments by invoice id.
     */
    List<Payment> findByInvoiceId(Long invoiceId);

    /**
     * Find payments within a date range.
     */
    @Query("SELECT p FROM Payment p WHERE p.paymentDate BETWEEN :startDate AND :endDate " +
           "ORDER BY p.paymentDate DESC")
    List<Payment> findByDateRange(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate);

    /**
     * Find payments by status.
     */
    List<Payment> findByStatus(Payment.PaymentStatus status);

    /**
     * Find completed payments by customer id.
     */
    @Query("SELECT p FROM Payment p WHERE p.customer.id = :customerId AND p.status = 'COMPLETED'")
    List<Payment> findCompletedPaymentsByCustomerId(@Param("customerId") Long customerId);
}
