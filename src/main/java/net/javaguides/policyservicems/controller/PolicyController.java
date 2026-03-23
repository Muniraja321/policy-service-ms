package net.javaguides.policyservicems.controller;

import lombok.extern.slf4j.Slf4j;
import net.javaguides.policyservicems.dtos.PolicyRequest;
import net.javaguides.policyservicems.dtos.PolicyResponse;
import net.javaguides.policyservicems.dtos.PolicyUpdateRequest;
import net.javaguides.policyservicems.entity.Policy;
import net.javaguides.policyservicems.service.PolicyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/policies")
@Slf4j
public class PolicyController {

    private PolicyService policyService;

    public  PolicyController(PolicyService policyService){
        this.policyService = policyService;
    }
    @PostMapping()
    public ResponseEntity<PolicyResponse> createPolicy(@Validated @RequestBody PolicyRequest policyRequest){

        log.info("received request to create Policy for customerId = {}",policyRequest.getCustomerId());

        PolicyResponse response =  policyService.createPolicy(policyRequest);

        return new ResponseEntity<>(response,HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<PolicyResponse> getPolicy(@PathVariable Long id){

        log.info("fetching policy with id ={}",id);

        PolicyResponse response = policyService.getPolicy(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PolicyResponse> updatePolicy(@PathVariable Long id,  @Validated @RequestBody PolicyUpdateRequest policyUpdateRequest){

        log.info("received request to update Policy for customerId = {}", id);

       PolicyResponse response =  policyService.updatePolicy(id,policyUpdateRequest);

       return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PolicyResponse> cancelPolicy(@PathVariable Long id){

        log.info("received request to cancel the policy with id: " + id);

        PolicyResponse policyResponse = policyService.cancelPolicy(id);

        return ResponseEntity.ok(policyResponse);
    }


}
