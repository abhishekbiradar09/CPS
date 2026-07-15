package com.traincote.claimprocessingsystem.service;

import com.traincote.claimprocessingsystem.dto.ClaimSubmissionRequest;
import com.traincote.claimprocessingsystem.entity.Claim;
import com.traincote.claimprocessingsystem.enums.ClaimStatus;

import java.util.List;

public interface ClaimService {


    Claim submitClaim(Claim claim);

    Claim submitClaim(ClaimSubmissionRequest request);

    List<Claim> getAllClaims();

    List<Claim> getClaimsByCustomer(Long customerId);

    List<Claim> getClaimsByOfficer(Long officerId);

    Claim getClaimById(Long id);

    Claim updateClaimStatus(Long claimId, ClaimStatus status);

    Claim createClaim(Claim claim);

    Claim updateClaim(Long id, Claim claim);

    void deleteClaim(Long id);

    Claim assignClaimsOfficer(Long claimid, Long officerId);


}
