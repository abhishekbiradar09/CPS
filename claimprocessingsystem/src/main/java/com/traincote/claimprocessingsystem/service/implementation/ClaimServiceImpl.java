package com.traincote.claimprocessingsystem.service.implementation;

import com.traincote.claimprocessingsystem.dto.ClaimSubmissionRequest;
import com.traincote.claimprocessingsystem.entity.Claim;
import com.traincote.claimprocessingsystem.entity.Policy;
import com.traincote.claimprocessingsystem.entity.User;
import com.traincote.claimprocessingsystem.enums.ClaimStatus;
import com.traincote.claimprocessingsystem.enums.Role;
import com.traincote.claimprocessingsystem.exception.ResourceNotFoundException;
import com.traincote.claimprocessingsystem.repo.ClaimRepository;
import com.traincote.claimprocessingsystem.repo.PolicyRepository;
import com.traincote.claimprocessingsystem.repo.UserRepository;
import com.traincote.claimprocessingsystem.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaimServiceImpl implements ClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public Claim submitClaim(Claim claim) {

        claim.setStatus(ClaimStatus.PENDING);

        return claimRepository.save(claim);
    }

    @Override
    public Claim submitClaim(ClaimSubmissionRequest request) {

        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer Not Found"));

        if (customer.getRole() != Role.CUSTOMER) {
            throw new IllegalArgumentException("User is not a customer");
        }

        Policy policy = policyRepository.findById(request.getPolicyId())
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

        Claim claim = new Claim();
        claim.setClaimAmount(request.getClaimAmount());
        claim.setClaimReason(request.getClaimReason());
        claim.setClaimDate(request.getClaimDate());
        claim.setCustomer(customer);
        claim.setPolicy(policy);
        claim.setStatus(ClaimStatus.PENDING);

        return claimRepository.save(claim);
    }

    @Override
    public List<Claim> getAllClaims() {

        return claimRepository.findAll();
    }

    @Override
    public List<Claim> getClaimsByCustomer(Long customerId) {

        return claimRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Claim> getClaimsByOfficer(Long officerId) {

        return claimRepository.findByClaimsOfficerId(officerId);
    }

    @Override
    public Claim getClaimById(Long id) {

        return claimRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Claim Not Found"));
    }


    @Override
    public Claim assignClaimsOfficer(Long claimId, Long officerId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        User officer = userRepository.findById(officerId)
                .orElseThrow(() -> new ResourceNotFoundException("Claims Officer Not Found"));

        if (officer.getRole() != Role.CLAIMS_OFFICER) {
            throw new IllegalArgumentException("User is not a claims officer");
        }

        claim.setClaimsOfficer(officer);

        return claimRepository.save(claim);
    }


    @Override
    public Claim updateClaimStatus(Long claimId, ClaimStatus status) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        claim.setStatus(status);

        return claimRepository.save(claim);
    }

    @Override
    public Claim createClaim(Claim claim) {
        return claimRepository.save(claim);
    }

    @Override
    public Claim updateClaim(Long id, Claim claim) {

        Claim existingClaim = claimRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        existingClaim.setClaimAmount(claim.getClaimAmount());
        existingClaim.setClaimDate(claim.getClaimDate());
        existingClaim.setClaimReason(claim.getClaimReason());
        existingClaim.setStatus(claim.getStatus());

        return claimRepository.save(existingClaim);
    }

    @Override
    public void deleteClaim(Long id) {

        Claim claim = claimRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        claimRepository.delete(claim);
    }

}
