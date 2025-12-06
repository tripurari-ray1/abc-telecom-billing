package com.abctelecom.billing.repository;

import com.abctelecom.billing.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Service entity.
 */
@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    /**
     * Find service by phone number.
     */
    Optional<Service> findByPhoneNumber(String phoneNumber);

    /**
     * Find all services for a customer.
     */
    List<Service> findByCustomerId(Long customerId);

    /**
     * Find active services for a customer.
     */
    @Query("SELECT s FROM Service s WHERE s.customer.id = :customerId AND s.status = 'ACTIVE'")
    List<Service> findActiveServicesByCustomerId(@Param("customerId") Long customerId);

    /**
     * Check if phone number exists.
     */
    boolean existsByPhoneNumber(String phoneNumber);
}
