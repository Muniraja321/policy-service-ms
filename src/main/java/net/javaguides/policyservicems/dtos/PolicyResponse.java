package net.javaguides.policyservicems.dtos;

import lombok.Getter;
import lombok.Setter;
import net.javaguides.policyservicems.common.PolicyStatus;
import net.javaguides.policyservicems.common.PolicyType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class PolicyResponse {

    private Long id;

    private Long customerId;

    private String policyNumber;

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
