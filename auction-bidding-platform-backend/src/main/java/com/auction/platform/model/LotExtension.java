package com.auction.platform.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "lot_extensions")
public class LotExtension {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ext_id", updatable = false, nullable = false)
    private UUID extId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @Column(name = "extension_number", nullable = false)
    private Integer extensionNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "extended_by_bid_id")
    private Bid extendedByBid;

    @Column(name = "original_end_at", nullable = false)
    private LocalDateTime originalEndAt;

    @Column(name = "new_end_at", nullable = false)
    private LocalDateTime newEndAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public LotExtension() {}

    public LotExtension(UUID extId, Lot lot, Integer extensionNumber, Bid extendedByBid, LocalDateTime originalEndAt, LocalDateTime newEndAt, LocalDateTime createdAt) {
        this.extId = extId;
        this.lot = lot;
        this.extensionNumber = extensionNumber;
        this.extendedByBid = extendedByBid;
        this.originalEndAt = originalEndAt;
        this.newEndAt = newEndAt;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }

    public UUID getExtId() { return extId; }
    public void setExtId(UUID extId) { this.extId = extId; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public Integer getExtensionNumber() { return extensionNumber; }
    public void setExtensionNumber(Integer extensionNumber) { this.extensionNumber = extensionNumber; }

    public Bid getExtendedByBid() { return extendedByBid; }
    public void setExtendedByBid(Bid extendedByBid) { this.extendedByBid = extendedByBid; }

    public LocalDateTime getOriginalEndAt() { return originalEndAt; }
    public void setOriginalEndAt(LocalDateTime originalEndAt) { this.originalEndAt = originalEndAt; }

    public LocalDateTime getNewEndAt() { return newEndAt; }
    public void setNewEndAt(LocalDateTime newEndAt) { this.newEndAt = newEndAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID extId;
        private Lot lot;
        private Integer extensionNumber;
        private Bid extendedByBid;
        private LocalDateTime originalEndAt;
        private LocalDateTime newEndAt;
        private LocalDateTime createdAt;

        public Builder extId(UUID extId) { this.extId = extId; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder extensionNumber(Integer extensionNumber) { this.extensionNumber = extensionNumber; return this; }
        public Builder extendedByBid(Bid extendedByBid) { this.extendedByBid = extendedByBid; return this; }
        public Builder originalEndAt(LocalDateTime originalEndAt) { this.originalEndAt = originalEndAt; return this; }
        public Builder newEndAt(LocalDateTime newEndAt) { this.newEndAt = newEndAt; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public LotExtension build() {
            return new LotExtension(extId, lot, extensionNumber, extendedByBid, originalEndAt, newEndAt, createdAt);
        }
    }
}
