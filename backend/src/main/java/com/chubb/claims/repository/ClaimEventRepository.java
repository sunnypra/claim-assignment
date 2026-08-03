package com.chubb.claims.repository;

import com.chubb.claims.domain.ClaimEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClaimEventRepository extends JpaRepository<ClaimEvent, Long> {
    List<ClaimEvent> findByClaimIdOrderByTimestampDesc(Long claimId);
}
