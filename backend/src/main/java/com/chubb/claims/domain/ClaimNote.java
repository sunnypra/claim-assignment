package com.chubb.claims.domain;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="claim_notes")
public class ClaimNote {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long claimId;
    private Long authorId;
    private String content;
    private LocalDateTime createdAt;
    private Boolean isInfoRequest;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Boolean getIsInfoRequest() { return isInfoRequest; }
    public void setIsInfoRequest(Boolean isInfoRequest) { this.isInfoRequest = isInfoRequest; }
}