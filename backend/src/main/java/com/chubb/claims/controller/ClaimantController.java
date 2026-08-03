package com.chubb.claims.controller;
import com.chubb.claims.domain.Claim;
import com.chubb.claims.domain.User;
import com.chubb.claims.dto.ClaimSubmitRequest;
import com.chubb.claims.dto.NoteRequest;
import com.chubb.claims.repository.UserRepository;
import com.chubb.claims.service.ClaimService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimantController {
    private final ClaimService claimService;
    private final UserRepository userRepo;
    public ClaimantController(ClaimService claimService, UserRepository userRepo) {
        this.claimService = claimService; this.userRepo = userRepo;
    }
    private User getUser(Principal p) { return userRepo.findByEmail(p.getName()).orElseThrow(); }
    
    @PostMapping
    public ResponseEntity<Claim> submitClaim(@RequestBody ClaimSubmitRequest req, Principal p) {
        return ResponseEntity.ok(claimService.submitClaim(req, getUser(p).getId()));
    }
    @GetMapping("/my")
    public ResponseEntity<List<Claim>> getMyClaims(Principal p) {
        return ResponseEntity.ok(claimService.getMyClaims(getUser(p).getId()));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Claim> getClaim(@PathVariable Long id) {
        return ResponseEntity.ok(claimService.getClaim(id));
    }
    @PostMapping("/{id}/notes")
    public ResponseEntity<?> addNote(@PathVariable Long id, @RequestBody NoteRequest req, Principal p) {
        return ResponseEntity.ok(claimService.addNote(id, req, getUser(p).getId()));
    }
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<Claim> withdrawClaim(@PathVariable Long id, Principal p) {
        return ResponseEntity.ok(claimService.updateStatus(id, "WITHDRAWN", getUser(p).getId()));
    }
}