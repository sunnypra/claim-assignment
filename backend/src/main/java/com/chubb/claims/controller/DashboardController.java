package com.chubb.claims.controller;
import com.chubb.claims.domain.Claim;
import com.chubb.claims.domain.ClaimStatus;
import com.chubb.claims.domain.User;
import com.chubb.claims.repository.UserRepository;
import com.chubb.claims.service.ClaimService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final ClaimService claimService;
    private final UserRepository userRepo;
    public DashboardController(ClaimService claimService, UserRepository userRepo) {
        this.claimService = claimService;
        this.userRepo = userRepo;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        List<Claim> all = claimService.getAllClaims();
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalClaims", all.size());
        summary.put("pendingReview", all.stream().filter(c -> c.getStatus() == ClaimStatus.SUBMITTED).count());
        summary.put("inReview", all.stream().filter(c -> c.getStatus() == ClaimStatus.IN_REVIEW).count());
        summary.put("settled", all.stream().filter(c -> c.getStatus() == ClaimStatus.SETTLED).count());
        summary.put("rejected", all.stream().filter(c -> c.getStatus() == ClaimStatus.REJECTED).count());

        BigDecimal totalExposure = all.stream()
            .filter(c -> c.getStatus() != ClaimStatus.SETTLED && c.getStatus() != ClaimStatus.REJECTED && c.getStatus() != ClaimStatus.WITHDRAWN)
            .map(c -> c.getEstimatedLoss() != null ? c.getEstimatedLoss() : BigDecimal.ZERO)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        summary.put("totalExposure", totalExposure);
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/exposure")
    public ResponseEntity<List<Map<String, Object>>> getExposure() {
        List<Claim> all = claimService.getAllClaims();
        Map<String, List<Claim>> byMarket = all.stream().collect(Collectors.groupingBy(Claim::getMarket));
        List<Map<String, Object>> result = new ArrayList<>();
        byMarket.forEach((market, claims) -> {
            Map<String, Object> entry = new HashMap<>();
            entry.put("market", market);
            entry.put("claimCount", claims.size());
            entry.put("totalExposure", claims.stream()
                .map(c -> c.getEstimatedLoss() != null ? c.getEstimatedLoss() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
            result.add(entry);
        });
        return ResponseEntity.ok(result);
    }

    @GetMapping("/workload")
    public ResponseEntity<List<Map<String, Object>>> getWorkload() {
        List<Claim> all = claimService.getAllClaims();
        Map<Long, List<Claim>> byAssignee = all.stream()
            .filter(c -> c.getAssigneeId() != null)
            .collect(Collectors.groupingBy(Claim::getAssigneeId));
        List<Map<String, Object>> result = new ArrayList<>();
        byAssignee.forEach((assigneeId, claims) -> {
            Map<String, Object> entry = new HashMap<>();
            Optional<User> user = userRepo.findById(assigneeId);
            entry.put("officerName", user.map(u -> u.getFirstName() + " " + u.getLastName()).orElse("Unknown"));
            entry.put("assignedClaims", claims.size());
            entry.put("resolvedClaims", claims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.SETTLED || c.getStatus() == ClaimStatus.REJECTED)
                .count());
            result.add(entry);
        });
        return ResponseEntity.ok(result);
    }
}