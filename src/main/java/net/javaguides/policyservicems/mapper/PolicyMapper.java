package net.javaguides.policyservicems.mapper;

import net.javaguides.policyservicems.dtos.PolicyRequest;
import net.javaguides.policyservicems.dtos.PolicyResponse;
import net.javaguides.policyservicems.entity.Policy;

import java.util.Optional;

public class PolicyMapper {

    public static Policy toEntity(PolicyRequest request){

        Policy policy = new Policy();

        policy.setCustomerId(request.getCustomerId());
        policy.setPolicyType(request.getPolicyType());
        policy.setPremiumAmount(request.getPremiumAmount());
        policy.setCoverageAmount(request.getCoverageAmount());
        policy.setStartDate(request.getStartDate());
        policy.setEndDate(request.getEndDate());
        return policy;
    }

    public static PolicyResponse toResponse(Policy policy){
        PolicyResponse response = new PolicyResponse();

        response.setId(policy.getId());
        response.setPolicyNumber(policy.getPolicyNumber());
        response.setCustomerId(policy.getCustomerId());
        response.setPolicyType(policy.getPolicyType());
        response.setPremiumAmount(policy.getPremiumAmount());
        response.setCoverageAmount(policy.getCoverageAmount());
        response.setStartDate(policy.getStartDate());
        response.setEndDate(policy.getEndDate());
        response.setStatus(policy.getStatus());
        response.setCreatedAt(policy.getCreatedAt());
        response.setUpdatedAt(policy.getUpdatedAt());
        response.setCancelledAt(policy.getCancelledAt());
        return response;
    }
}
