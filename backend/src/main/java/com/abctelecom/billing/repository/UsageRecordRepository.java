package com.abctelecom.billing.repository;

import com.abctelecom.billing.entity.UsageRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for UsageRecord entity.
 */
@Repository
public interface UsageRecordRepository extends JpaRepository<UsageRecord, Long> {

    /**
     * Find usage records by service id.
     */
    List<UsageRecord> findByServiceId(Long serviceId);

    /**
     * Find usage records within a date range.
     */
    @Query("SELECT u FROM UsageRecord u WHERE u.service.id = :serviceId " +
           "AND u.usageDate BETWEEN :startDate AND :endDate ORDER BY u.usageDate DESC")
    List<UsageRecord> findByServiceIdAndDateRange(
        @Param("serviceId") Long serviceId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate);

    /**
     * Find usage records by date.
     */
    List<UsageRecord> findByUsageDate(LocalDate usageDate);
}
