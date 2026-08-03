package com.chubb.claims.service;
import com.chubb.claims.domain.*;
import com.chubb.claims.dto.*;
import com.chubb.claims.exception.ResourceNotFoundException;
import com.chubb.claims.repository.ClaimRepository;
import com.chubb.claims.repository.ClaimNoteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class ClaimService {
    private final ClaimRepository claimRepo;
    private final ClaimNoteRepository noteRepo;
    private final EventService eventService;
    public ClaimService(ClaimRepository claimRepo, ClaimNoteRepository noteRepo, EventService eventService) {
        this.claimRepo = claimRepo; this.noteRepo = noteRepo; this.eventService = eventService;
    }
    public Claim submitClaim(ClaimSubmitRequest req, Long userId) {
        Claim c = new Claim();
        c.setClaimNumber("CLM-" + System.currentTimeMillis());
        c.setClaimantId(userId);
        c.setClaimType(ClaimType.valueOf(req.getClaimType()));
        c.setStatus(ClaimStatus.SUBMITTED);
        c.setDescription(req.getDescription());
        c.setIncidentDate(req.getIncidentDate());
        c.setIncidentLocation(req.getIncidentLocation());
        c.setPolicyNumber(req.getPolicyNumber());
        c.setEstimatedLoss(req.getEstimatedLoss());
        c.setMarket("Singapore");
        Claim saved = claimRepo.save(c);
        eventService.logEvent(saved.getId(), "SUBMITTED", null, "SUBMITTED", userId.toString(), "");
        return saved;
    }
    public List<Claim> getMyClaims(Long userId) {
        return claimRepo.findByClaimantId(userId);
    }
    public List<Claim> getAllClaims() {
        return claimRepo.findAll();
    }
    public Claim getClaim(Long id) {
        return claimRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Claim not found"));
    }
    public Claim updateStatus(Long id, String status, Long userId) {
        Claim c = getClaim(id);
        String oldStatus = c.getStatus().name();
        c.setStatus(ClaimStatus.valueOf(status));
        Claim saved = claimRepo.save(c);
        eventService.logEvent(id, "STATUS_CHANGE", oldStatus, status, userId.toString(), "");
        return saved;
    }
    public Claim assignClaim(Long id, Long assigneeId, Long userId) {
        Claim c = getClaim(id);
        c.setAssigneeId(assigneeId);
        Claim saved = claimRepo.save(c);
        eventService.logEvent(id, "ASSIGNED", c.getStatus().name(), c.getStatus().name(), userId.toString(), "Assignee: " + assigneeId);
        return saved;
    }
    public ClaimNote addNote(Long claimId, NoteRequest req, Long userId) {
        ClaimNote n = new ClaimNote();
        n.setClaimId(claimId);
        n.setAuthorId(userId);
        n.setContent(req.getContent());
        n.setIsInfoRequest(req.getIsInfoRequest() != null ? req.getIsInfoRequest() : false);
        n.setCreatedAt(LocalDateTime.now());
        return noteRepo.save(n);
    }
}