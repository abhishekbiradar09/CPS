package com.traincote.claimprocessingsystem.service;

import com.traincote.claimprocessingsystem.entity.Policy;

import java.util.List;

public interface PolicyService {

    Policy addPolicy(Policy policy);

    List<Policy> getAllPolicies();

    Policy getPolicyById(Long policyId);

    Policy updatePolicy(Long policyId, Policy policy);

    void deletePolicy(Long policyId);

}
