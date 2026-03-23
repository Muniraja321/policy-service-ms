package net.javaguides.policyservicems.dtos;

import lombok.Getter;
import lombok.Setter;
import net.javaguides.policyservicems.common.PolicyType;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

@Getter
@Setter
public class PolicyRequest {

    @NotNull
    private Long customerId;
    @NotNull
    private PolicyType policyType;
    @NotNull
    private Double premiumAmount;
    @NotNull
    private Double coverageAmount;
    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;
}
