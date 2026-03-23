package net.javaguides.policyservicems;

import java.net.*;

import net.javaguides.policyservicems.common.PolicyStatus;
import net.javaguides.policyservicems.dtos.PolicyRequest;
import net.javaguides.policyservicems.dtos.PolicyUpdateRequest;
import net.javaguides.policyservicems.entity.Policy;
import net.javaguides.policyservicems.exceptionhandling.InvalidPolicyStateException;
import net.javaguides.policyservicems.exceptionhandling.PolicyAlreadyCancelledException;
import net.javaguides.policyservicems.exceptionhandling.PolicyNotFoundException;
import net.javaguides.policyservicems.repository.PolicyRepository;
import net.javaguides.policyservicems.service.PolicyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PolicyServiceTest {

    private PolicyRepository policyRepository;
    private PolicyService policyService;

    @BeforeEach
    void setup() {
        policyRepository = mock(PolicyRepository.class);
        policyService = new PolicyService(policyRepository);
    }

    @Test
    void testCreatePolicy() {
        PolicyRequest request = new PolicyRequest();
        request.setCustomerId(101L);
        request.setPremiumAmount(5000.0);
        request.setCoverageAmount(100000.0);

        Policy savedPolicy = new Policy();
        savedPolicy.setId(1L);
        savedPolicy.setCustomerId(request.getCustomerId());
        savedPolicy.setPremiumAmount(request.getPremiumAmount());
        savedPolicy.setCoverageAmount(request.getCoverageAmount());
        savedPolicy.setPolicyNumber("UUID123");
        savedPolicy.setStatus(PolicyStatus.ACTIVE);
        savedPolicy.setCreatedAt(LocalDateTime.now());

        when(policyRepository.save(any(Policy.class))).thenReturn(savedPolicy);

        var response = policyService.createPolicy(request);
        assertEquals(savedPolicy.getId(), response.getId());
        assertEquals(PolicyStatus.ACTIVE, response.getStatus());
        verify(policyRepository, times(1)).save(any(Policy.class));
    }

    @Test
    void testGetPolicyNotFound() {
        when(policyRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(PolicyNotFoundException.class, () -> policyService.getPolicy(1L));
    }

    @Test
    void testCancelPolicyAlreadyCancelled() {
        Policy policy = new Policy();
        policy.setId(1L);
        policy.setStatus(PolicyStatus.CANCELLED);

        when(policyRepository.findById(1L)).thenReturn(Optional.of(policy));

        assertThrows(PolicyAlreadyCancelledException.class, () -> policyService.cancelPolicy(1L));
    }

    @Test
    void testUpdatePolicyInvalidState() {
        Policy policy = new Policy();
        policy.setId(1L);
        policy.setStatus(PolicyStatus.CANCELLED);

        when(policyRepository.findById(1L)).thenReturn(Optional.of(policy));

        PolicyUpdateRequest updateRequest = new PolicyUpdateRequest();
        updateRequest.setPremiumAmount(6000.0);

        assertThrows(InvalidPolicyStateException.class, () -> policyService.updatePolicy(1L, updateRequest));
    }
}