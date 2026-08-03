package com.chubb.claims.controller;
import com.chubb.claims.domain.Claim;
import com.chubb.claims.domain.User;
import com.chubb.claims.dto.AssignRequest;
import com.chubb.claims.dto.NoteRequest;
import com.chubb.claims.dto.SettleRequest;
import com.chubb.claims.dto.StatusRequest;
import com.chubb.claims.repository.UserRepository;
import com.chubb.claims.service.ClaimService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/staff/claims")
public class StaffController {
    private final ClaimService claimService;
    private final UserRepository userRepo;
    public StaffController(ClaimService claimService, UserRepository userRepo) {
        this.claimService = claimService; this.userRepo = userRepo;
    }
    private User getUser(Principal p) { return userRepo.findByEmail(p.getName()).orElseThrow(); }

    @GetMapping
    public ResponseEntity<List<Claim>> getAllClaims() {
        return ResponseEntity.ok(claimService.getAllClaims());
    }
    @PutMapping("/{id}/assign")
    public ResponseEntity<Claim> assignClaim(@PathVariable Long id, @RequestBody AssignRequest req, Principal p) {
        return ResponseEntity.ok(claimService.assignClaim(id, req.getAssigneeId(), getUser(p).getId()));
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<Claim> updateStatus(@PathVariable Long id, @RequestBody StatusRequest req, Principal p) {
        return ResponseEntity.ok(claimService.updateStatus(id, req.getStatus(), getUser(p).getId()));
    }
    @PostMapping("/{id}/notes")
    public ResponseEntity<?> addNote(@PathVariable Long id, @RequestBody NoteRequest req, Principal p) {
        return ResponseEntity.ok(claimService.addNote(id, req, getUser(p).getId()));
    }
    @PutMapping("/{id}/settle")
    public ResponseEntity<Claim> settleClaim(@PathVariable Long id, @RequestBody SettleRequest req, Principal p) {
        Claim c = claimService.getClaim(id);
        c.setSettledAmount(req.getSettledAmount());
        return ResponseEntity.ok(claimService.updateStatus(id, "SETTLED", getUser(p).getId()));
    }
    @PutMapping("/{id}/reject")
    public ResponseEntity<Claim> rejectClaim(@PathVariable Long id, Principal p) {
        return ResponseEntity.ok(claimService.updateStatus(id, "REJECTED", getUser(p).getId()));
    }
    @PutMapping("/{id}/request-info")
    public ResponseEntity<Claim> requestInfo(@PathVariable Long id, Principal p) {
        return ResponseEntity.ok(claimService.updateStatus(id, "INFO_REQUIRED", getUser(p).getId()));
    }
}