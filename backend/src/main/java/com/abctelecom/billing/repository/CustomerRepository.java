package com.abctelecom.billing.repository;

import com.abctelecom.billing.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Customer entity.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Find customer by account number.
     */
    Optional<Customer> findByAccountNumber(String accountNumber);

    /**
     * Find customer by email.
     */
    Optional<Customer> findByEmail(String email);

    /**
     * Find customer by user id.
     */
    Optional<Customer> findByUserId(Long userId);

    /**
     * Check if account number exists.
     */
    boolean existsByAccountNumber(String accountNumber);

    /**
     * Find customers by status.
     */
    @Query("SELECT c FROM Customer c WHERE c.status = :status")
    java.util.List<Customer> findByStatus(@Param("status") Customer.CustomerStatus status);
}
