package net.javaguides.policyservicems.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
@Getter
@Setter
//@Data
//@ToString
public class PolicyUpdateRequest {

    private Double premiumAmount;

    private Double coverageAmount;

    private LocalDate endDate;
}
