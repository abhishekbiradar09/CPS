package com.traincote.claimprocessingsystem.service.implementation;


import com.traincote.claimprocessingsystem.entity.Policy;
import com.traincote.claimprocessingsystem.exception.ResourceNotFoundException;
import com.traincote.claimprocessingsystem.repo.PolicyRepository;
import com.traincote.claimprocessingsystem.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public Policy addPolicy(Policy policy) {

        if(policyRepository.existsByPolicyNumber(policy.getPolicyNumber())) {
            throw new IllegalArgumentException("Policy Number already exists");
        }

        return policyRepository.save(policy);
    }

    @Override
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    @Override
    public Policy getPolicyById(Long policyId) {

        return policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

    }

    @Override
    public Policy updatePolicy(Long policyId, Policy policy) {

        Policy existingPolicy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

        existingPolicy.setPolicyNumber(policy.getPolicyNumber());
        existingPolicy.setPolicyName(policy.getPolicyName());
        existingPolicy.setCoverageAmount(policy.getCoverageAmount());
        existingPolicy.setPremium(policy.getPremium());
        existingPolicy.setStartDate(policy.getStartDate());
        existingPolicy.setEndDate(policy.getEndDate());
        existingPolicy.setDescription(policy.getDescription());

        return policyRepository.save(existingPolicy);

    }

    @Override
    public void deletePolicy(Long policyId) {

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

        policyRepository.delete(policy);

    }

}