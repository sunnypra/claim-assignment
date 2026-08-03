package com.chubb.claims.service;
import com.chubb.claims.domain.ClaimEvent;
import com.chubb.claims.repository.ClaimEventRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class EventService {
    private final ClaimEventRepository repository;
    public EventService(ClaimEventRepository repository) { this.repository = repository; }
    public void logEvent(Long claimId, String type, String oldStatus, String newStatus, String by, String payload) {
        ClaimEvent e = new ClaimEvent();
        e.setClaimId(claimId);
        e.setEventType(type);
        e.setOldStatus(oldStatus);
        e.setNewStatus(newStatus);
        e.setTriggeredBy(by);
        e.setPayload(payload);
        e.setTimestamp(LocalDateTime.now());
        repository.save(e);
        System.out.println("Event Logged: " + type + " for Claim " + claimId);
    }
}