package net.javaguides.policyservicems.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import net.javaguides.policyservicems.common.PolicyStatus;
import net.javaguides.policyservicems.common.PolicyType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "policies")
@Getter
@Setter
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyNumber;

    private Long customerId;

    @Enumerated(EnumType.STRING)
    private PolicyType policyType;

    private Double premiumAmount;

    private Double coverageAmount;

    private LocalDate startDate;

    private LocalDate endDate;

    private PolicyStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime cancelledAt;

}
