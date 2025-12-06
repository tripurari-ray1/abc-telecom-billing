package com.abctelecom.billing.repository;

import com.abctelecom.billing.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Invoice entity.
 */
@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    /**
     * Find invoice by invoice number.
     */
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

    /**
     * Find invoices by customer id.
     */
    List<Invoice> findByCustomerId(Long customerId);

    /**
     * Find invoices by customer id and status.
     */
    @Query("SELECT i FROM Invoice i WHERE i.customer.id = :customerId " +
           "AND i.status = :status ORDER BY i.invoiceDate DESC")
    List<Invoice> findByCustomerIdAndStatus(
        @Param("customerId") Long customerId,
        @Param("status") Invoice.InvoiceStatus status);

    /**
     * Find invoices within a date range.
     */
    @Query("SELECT i FROM Invoice i WHERE i.invoiceDate BETWEEN :startDate AND :endDate")
    List<Invoice> findByDateRange(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate);

    /**
     * Find overdue invoices.
     */
    @Query("SELECT i FROM Invoice i WHERE i.dueDate < CURRENT_DATE AND i.paymentStatus != 'PAID'")
    List<Invoice> findOverdueInvoices();
}
