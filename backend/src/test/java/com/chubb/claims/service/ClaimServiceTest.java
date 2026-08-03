package com.chubb.claims.service;
import com.chubb.claims.domain.Claim;
import com.chubb.claims.domain.ClaimType;
import com.chubb.claims.dto.ClaimSubmitRequest;
import com.chubb.claims.repository.ClaimRepository;
import com.chubb.claims.repository.ClaimNoteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ClaimServiceTest {
    @Mock private ClaimRepository claimRepo;
    @Mock private ClaimNoteRepository noteRepo;
    @Mock private EventService eventService;
    @InjectMocks private ClaimService claimService;

    @Test
    public void testSubmitClaim() {
        ClaimSubmitRequest req = new ClaimSubmitRequest();
        req.setClaimType("MOTOR");
        req.setDescription("Crash");
        
        Claim saved = new Claim();
        saved.setId(1L);
        saved.setClaimType(ClaimType.MOTOR);
        saved.setDescription("Crash");
        
        when(claimRepo.save(any(Claim.class))).thenReturn(saved);
        
        Claim result = claimService.submitClaim(req, 1L);
        assertNotNull(result);
        assertEquals(ClaimType.MOTOR, result.getClaimType());
    }
}
