package com.auction.platform.model;

import com.auction.platform.model.enums.BidStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "bids")
public class Bid {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "bid_id", updatable = false, nullable = false)
    private UUID bidId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bidder_id", nullable = false)
    private User bidder;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "is_proxy")
    private Boolean isProxy;

    @Column(name = "proxy_max")
    private BigDecimal proxyMax;

    @Column(name = "bid_at", nullable = false)
    private LocalDateTime bidAt;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "device_fingerprint")
    private String deviceFingerprint;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BidStatus status;

    public Bid() {}

    public Bid(UUID bidId, Lot lot, User bidder, BigDecimal amount, Boolean isProxy, BigDecimal proxyMax, LocalDateTime bidAt, String ipAddress, String deviceFingerprint, BidStatus status) {
        this.bidId = bidId;
        this.lot = lot;
        this.bidder = bidder;
        this.amount = amount;
        this.isProxy = isProxy;
        this.proxyMax = proxyMax;
        this.bidAt = bidAt;
        this.ipAddress = ipAddress;
        this.deviceFingerprint = deviceFingerprint;
        this.status = status;
    }

    @PrePersist
    protected void onCreate() {
        if (bidAt == null) bidAt = LocalDateTime.now();
        if (isProxy == null) isProxy = false;
        if (status == null) status = BidStatus.ACTIVE;
    }

    public UUID getBidId() { return bidId; }
    public void setBidId(UUID bidId) { this.bidId = bidId; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public User getBidder() { return bidder; }
    public void setBidder(User bidder) { this.bidder = bidder; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Boolean getIsProxy() { return isProxy; }
    public void setIsProxy(Boolean proxy) { isProxy = proxy; }

    public BigDecimal getProxyMax() { return proxyMax; }
    public void setProxyMax(BigDecimal proxyMax) { this.proxyMax = proxyMax; }

    public LocalDateTime getBidAt() { return bidAt; }
    public void setBidAt(LocalDateTime bidAt) { this.bidAt = bidAt; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getDeviceFingerprint() { return deviceFingerprint; }
    public void setDeviceFingerprint(String deviceFingerprint) { this.deviceFingerprint = deviceFingerprint; }

    public BidStatus getStatus() { return status; }
    public void setStatus(BidStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID bidId;
        private Lot lot;
        private User bidder;
        private BigDecimal amount;
        private Boolean isProxy;
        private BigDecimal proxyMax;
        private LocalDateTime bidAt;
        private String ipAddress;
        private String deviceFingerprint;
        private BidStatus status;

        public Builder bidId(UUID bidId) { this.bidId = bidId; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder bidder(User bidder) { this.bidder = bidder; return this; }
        public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder isProxy(Boolean isProxy) { this.isProxy = isProxy; return this; }
        public Builder proxyMax(BigDecimal proxyMax) { this.proxyMax = proxyMax; return this; }
        public Builder bidAt(LocalDateTime bidAt) { this.bidAt = bidAt; return this; }
        public Builder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
        public Builder deviceFingerprint(String deviceFingerprint) { this.deviceFingerprint = deviceFingerprint; return this; }
        public Builder status(BidStatus status) { this.status = status; return this; }

        public Bid build() {
            return new Bid(bidId, lot, bidder, amount, isProxy, proxyMax, bidAt, ipAddress, deviceFingerprint, status);
        }
    }
}
