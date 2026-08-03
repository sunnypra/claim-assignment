package com.chubb.claims.repository;

import com.chubb.claims.domain.ClaimNote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClaimNoteRepository extends JpaRepository<ClaimNote, Long> {
    List<ClaimNote> findByClaimId(Long claimId);
}
