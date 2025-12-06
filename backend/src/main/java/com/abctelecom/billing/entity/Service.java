package com.abctelecom.billing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Service entity representing different service plans offered to customers.
 */
@Entity
@Table(name = "services", uniqueConstraints = {
    @UniqueConstraint(columnNames = "phone_number")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "plan_name", nullable = false)
    private String planName;

    @Column(name = "plan_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private PlanType planType;

    @Column(name = "monthly_charge", nullable = false)
    private BigDecimal monthlyCharge;

    @Column(name = "data_limit_gb")
    private Integer dataLimitGb;

    @Column(name = "minutes_limit")
    private Integer minutesLimit;

    @Column(name = "sms_limit")
    private Integer smsLimit;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ServiceStatus status;

    @Column(name = "activation_date", nullable = false)
    private LocalDateTime activationDate;

    @Column(name = "deactivation_date")
    private LocalDateTime deactivationDate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Enum for plan types.
     */
    public enum PlanType {
        VOICE,
        DATA,
        VOICE_AND_DATA,
        UNLIMITED
    }

    /**
     * Enum for service status.
     */
    public enum ServiceStatus {
        ACTIVE,
        INACTIVE,
        SUSPENDED
    }
}
