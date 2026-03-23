package net.javaguides.policyservicems.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import net.javaguides.policyservicems.common.PolicyStatus;
import net.javaguides.policyservicems.dtos.PolicyRequest;
import net.javaguides.policyservicems.dtos.PolicyResponse;
import net.javaguides.policyservicems.dtos.PolicyUpdateRequest;
import net.javaguides.policyservicems.entity.Policy;
import net.javaguides.policyservicems.exceptionhandling.InvalidPolicyStateException;
import net.javaguides.policyservicems.exceptionhandling.PolicyAlreadyCancelledException;
import net.javaguides.policyservicems.exceptionhandling.PolicyNotFoundException;
import net.javaguides.policyservicems.mapper.PolicyMapper;
import net.javaguides.policyservicems.repository.PolicyRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class PolicyService {

    private PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository){
        this.policyRepository = policyRepository;
    }

    public PolicyResponse createPolicy(PolicyRequest policyRequest){

        log.info("creating policy for customerId={}",policyRequest.getCustomerId());

        Policy policy = PolicyMapper.toEntity(policyRequest);

        policy.setPolicyNumber(UUID.randomUUID().toString());
        policy.setStatus(PolicyStatus.ACTIVE);
        policy.setCreatedAt(LocalDateTime.now());

        Policy savedPolicy = policyRepository.save(policy);

        log.info("policy created successfully with id={}",savedPolicy.getId());

        return PolicyMapper.toResponse(savedPolicy);
    }

    @Cacheable(value = "policies",key = "#id")
    public PolicyResponse getPolicy(Long id){

        log.info("fetching policy from DB for id ={}",id);

       Policy policy =  policyRepository.findById(id).orElseThrow(()-> new PolicyNotFoundException("Policy not found with this id: " + id));
        log.info("Policy fetched successfully: {}", policy.getId());
        return PolicyMapper.toResponse(policy);
    }

    @Transactional
    @CachePut(value = "policies",key = "#id")
    public PolicyResponse updatePolicy(Long id, PolicyUpdateRequest policyUpdateRequest) {

        log.info("Updating policy with id={}", id);

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() -> new PolicyNotFoundException("Policy not found with this id: " + id));

        if (PolicyStatus.CANCELLED.equals(policy.getStatus())) {
            log.warn("Cannot update cancelled policy id={}", id);
            throw new InvalidPolicyStateException("Cannot update a cancelled policy");
        }

        boolean isUpdated = false;

        if (policyUpdateRequest.getPremiumAmount() != null) {
            log.info("Updating premiumAmount: {} -> {}", policy.getPremiumAmount(), policyUpdateRequest.getPremiumAmount());
            policy.setPremiumAmount(policyUpdateRequest.getPremiumAmount());
            isUpdated = true;
        }

        if (policyUpdateRequest.getCoverageAmount() != null) {
            log.info("Updating coverageAmount: {} -> {}", policy.getCoverageAmount(), policyUpdateRequest.getCoverageAmount());
            policy.setCoverageAmount(policyUpdateRequest.getCoverageAmount());
            isUpdated = true;
        }

        if (policyUpdateRequest.getEndDate() != null) {
            log.info("Updating endDate: {} -> {}", policy.getEndDate(), policyUpdateRequest.getEndDate());
            policy.setEndDate(policyUpdateRequest.getEndDate());
            isUpdated = true;
        }

        if (isUpdated) {
            policy.setUpdatedAt(LocalDateTime.now());
            log.info("Policy id={} updated at {}", id, policy.getUpdatedAt());
        }else{
            log.info("No fields updated for policy id={}", id);
        }

        Policy updatedPolicy = policyRepository.save(policy);
        log.info("Policy update saved successfully: id={}, status={}", updatedPolicy.getId(), updatedPolicy.getStatus());
        return PolicyMapper.toResponse(updatedPolicy);
    }


    @Transactional
    @CacheEvict(value = "policies",key = "#id")
    public PolicyResponse cancelPolicy(Long id) {

        Policy policy = policyRepository.findById(id)
                .orElseThrow(() -> new PolicyNotFoundException("Policy not found with this id: " + id));

        if (PolicyStatus.CANCELLED.equals(policy.getStatus())) {
            log.warn("Policy id={} is already cancelled", id);
            throw new PolicyAlreadyCancelledException("Policy already cancelled");
        }

        policy.setStatus(PolicyStatus.CANCELLED);
        policy.setCancelledAt(LocalDateTime.now());
        policy.setUpdatedAt(LocalDateTime.now());

        log.info("Policy id={} marked as CANCELLED at {}", id, policy.getCancelledAt());

        Policy updatedPolicy = policyRepository.save(policy);

        log.info("Policy cancellation saved successfully: id={}, status={}", updatedPolicy.getId(), updatedPolicy.getStatus());

        return PolicyMapper.toResponse(updatedPolicy);
    }
}
