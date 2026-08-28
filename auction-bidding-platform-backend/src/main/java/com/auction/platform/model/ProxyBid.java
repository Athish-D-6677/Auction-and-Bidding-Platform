package com.auction.platform.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "proxy_bids")
public class ProxyBid {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "proxy_id", updatable = false, nullable = false)
    private UUID proxyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bidder_id", nullable = false)
    private User bidder;

    @Column(name = "max_amount", nullable = false)
    private BigDecimal maxAmount;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public ProxyBid() {}

    public ProxyBid(UUID proxyId, Lot lot, User bidder, BigDecimal maxAmount, Boolean isActive, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.proxyId = proxyId;
        this.lot = lot;
        this.bidder = bidder;
        this.maxAmount = maxAmount;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (isActive == null) isActive = true;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public UUID getProxyId() { return proxyId; }
    public void setProxyId(UUID proxyId) { this.proxyId = proxyId; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public User getBidder() { return bidder; }
    public void setBidder(User bidder) { this.bidder = bidder; }

    public BigDecimal getMaxAmount() { return maxAmount; }
    public void setMaxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean active) { isActive = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID proxyId;
        private Lot lot;
        private User bidder;
        private BigDecimal maxAmount;
        private Boolean isActive;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder proxyId(UUID proxyId) { this.proxyId = proxyId; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder bidder(User bidder) { this.bidder = bidder; return this; }
        public Builder maxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; return this; }
        public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public ProxyBid build() {
            return new ProxyBid(proxyId, lot, bidder, maxAmount, isActive, createdAt, updatedAt);
        }
    }
}
