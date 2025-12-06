package com.abctelecom.billing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * UsageRecord entity tracking customer usage metrics for billing purposes.
 */
@Entity
@Table(name = "usage_records", indexes = {
    @Index(name = "idx_service_date", columnList = "service_id,usage_date"),
    @Index(name = "idx_usage_date", columnList = "usage_date")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsageRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @Column(name = "usage_date", nullable = false)
    private LocalDate usageDate;

    @Column(name = "data_used_mb")
    private Long dataUsedMb;

    @Column(name = "minutes_used")
    private Long minutesUsed;

    @Column(name = "sms_sent")
    private Long smsSent;

    @Column(name = "international_minutes")
    private Long internationalMinutes;

    @Column(name = "roaming_data_mb")
    private Long roamingDataMb;

    @Column(name = "extra_charges", precision = 10, scale = 2)
    private BigDecimal extraCharges;

    @Column(name = "charge_amount", precision = 10, scale = 2)
    private BigDecimal chargeAmount;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
