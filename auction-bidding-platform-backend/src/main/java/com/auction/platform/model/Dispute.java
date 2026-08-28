package com.auction.platform.model;

import com.auction.platform.model.enums.DisputeStatus;
import com.auction.platform.model.enums.DisputeType;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "disputes")
public class Dispute {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "dispute_id", updatable = false, nullable = false)
    private UUID disputeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "raised_by", nullable = false)
    private User raisedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DisputeType type;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "evidence_urls", columnDefinition = "TEXT")
    private String evidenceUrls;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DisputeStatus status;

    @Column(columnDefinition = "TEXT")
    private String resolution;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Dispute() {}

    public Dispute(UUID disputeId, Lot lot, User raisedBy, DisputeType type, String description, String evidenceUrls, DisputeStatus status, String resolution, LocalDateTime resolvedAt, LocalDateTime createdAt) {
        this.disputeId = disputeId;
        this.lot = lot;
        this.raisedBy = raisedBy;
        this.type = type;
        this.description = description;
        this.evidenceUrls = evidenceUrls;
        this.status = status;
        this.resolution = resolution;
        this.resolvedAt = resolvedAt;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (status == null) status = DisputeStatus.OPEN;
    }

    public UUID getDisputeId() { return disputeId; }
    public void setDisputeId(UUID disputeId) { this.disputeId = disputeId; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public User getRaisedBy() { return raisedBy; }
    public void setRaisedBy(User raisedBy) { this.raisedBy = raisedBy; }

    public DisputeType getType() { return type; }
    public void setType(DisputeType type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEvidenceUrls() { return evidenceUrls; }
    public void setEvidenceUrls(String evidenceUrls) { this.evidenceUrls = evidenceUrls; }

    public DisputeStatus getStatus() { return status; }
    public void setStatus(DisputeStatus status) { this.status = status; }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID disputeId;
        private Lot lot;
        private User raisedBy;
        private DisputeType type;
        private String description;
        private String evidenceUrls;
        private DisputeStatus status;
        private String resolution;
        private LocalDateTime resolvedAt;
        private LocalDateTime createdAt;

        public Builder disputeId(UUID disputeId) { this.disputeId = disputeId; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder raisedBy(User raisedBy) { this.raisedBy = raisedBy; return this; }
        public Builder type(DisputeType type) { this.type = type; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder evidenceUrls(String evidenceUrls) { this.evidenceUrls = evidenceUrls; return this; }
        public Builder status(DisputeStatus status) { this.status = status; return this; }
        public Builder resolution(String resolution) { this.resolution = resolution; return this; }
        public Builder resolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Dispute build() {
            return new Dispute(disputeId, lot, raisedBy, type, description, evidenceUrls, status, resolution, resolvedAt, createdAt);
        }
    }
}
