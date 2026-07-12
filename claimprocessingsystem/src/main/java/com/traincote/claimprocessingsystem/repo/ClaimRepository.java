package com.traincote.claimprocessingsystem.repo;

import com.traincote.claimprocessingsystem.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByCustomerId(Long customerId);

    List<Claim> findByClaimsOfficerId(Long officerId);

}
