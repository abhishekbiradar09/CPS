package com.traincote.claimprocessingsystem.controller;


import com.traincote.claimprocessingsystem.dto.ClaimSubmissionRequest;
import com.traincote.claimprocessingsystem.entity.Claim;
import com.traincote.claimprocessingsystem.enums.ClaimStatus;
import com.traincote.claimprocessingsystem.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    // Customer submits a claim
    @PostMapping
    public Claim submitClaim(@RequestBody Claim claim) {
        return claimService.submitClaim(claim);
    }

    @PostMapping("/submit")
    public Claim submitClaimWithIds(@RequestBody ClaimSubmissionRequest request) {
        return claimService.submitClaim(request);
    }

    // Admin views all claims
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }

    // Customer views claim history
    @GetMapping("/customer/{customerId}")
    public List<Claim> getClaimsByCustomer(@PathVariable Long customerId) {
        return claimService.getClaimsByCustomer(customerId);
    }

    // Claims Officer views assigned claims
    @GetMapping("/officer/{officerId}")
    public List<Claim> getClaimsByOfficer(@PathVariable Long officerId) {
        return claimService.getClaimsByOfficer(officerId);
    }


    @PutMapping("/{claimId}/{status}")
    public Claim updateClaimStatus(@PathVariable Long claimId,
                                   @PathVariable ClaimStatus status) {

        return claimService.updateClaimStatus(claimId, status);
    }

    @PutMapping("/{claimId}/assign/{officerId}")
    public Claim assignClaimsOfficer(@PathVariable Long claimId,
                                     @PathVariable Long officerId) {

        return claimService.assignClaimsOfficer(claimId, officerId);
    }
}
