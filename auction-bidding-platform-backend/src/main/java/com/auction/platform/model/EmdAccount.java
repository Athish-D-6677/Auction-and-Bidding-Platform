package com.auction.platform.model;

import com.auction.platform.model.enums.EmdStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "emd_accounts")
public class EmdAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "emd_id", updatable = false, nullable = false)
    private UUID emdId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bidder_id", nullable = false)
    private User bidder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id")
    private Lot lot;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "razorpay_va_id")
    private String razorpayVaId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmdStatus status;

    @Column(name = "deposited_at")
    private LocalDateTime depositedAt;

    @Column(name = "refunded_at")
    private LocalDateTime refundedAt;

    public EmdAccount() {}

    public EmdAccount(UUID emdId, User bidder, Lot lot, BigDecimal amount, String razorpayVaId, EmdStatus status, LocalDateTime depositedAt, LocalDateTime refundedAt) {
        this.emdId = emdId;
        this.bidder = bidder;
        this.lot = lot;
        this.amount = amount;
        this.razorpayVaId = razorpayVaId;
        this.status = status;
        this.depositedAt = depositedAt;
        this.refundedAt = refundedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (depositedAt == null) depositedAt = LocalDateTime.now();
        if (status == null) status = EmdStatus.PENDING;
    }

    public UUID getEmdId() { return emdId; }
    public void setEmdId(UUID emdId) { this.emdId = emdId; }

    public User getBidder() { return bidder; }
    public void setBidder(User bidder) { this.bidder = bidder; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getRazorpayVaId() { return razorpayVaId; }
    public void setRazorpayVaId(String razorpayVaId) { this.razorpayVaId = razorpayVaId; }

    public EmdStatus getStatus() { return status; }
    public void setStatus(EmdStatus status) { this.status = status; }

    public LocalDateTime getDepositedAt() { return depositedAt; }
    public void setDepositedAt(LocalDateTime depositedAt) { this.depositedAt = depositedAt; }

    public LocalDateTime getRefundedAt() { return refundedAt; }
    public void setRefundedAt(LocalDateTime refundedAt) { this.refundedAt = refundedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID emdId;
        private User bidder;
        private Lot lot;
        private BigDecimal amount;
        private String razorpayVaId;
        private EmdStatus status;
        private LocalDateTime depositedAt;
        private LocalDateTime refundedAt;

        public Builder emdId(UUID emdId) { this.emdId = emdId; return this; }
        public Builder bidder(User bidder) { this.bidder = bidder; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder razorpayVaId(String razorpayVaId) { this.razorpayVaId = razorpayVaId; return this; }
        public Builder status(EmdStatus status) { this.status = status; return this; }
        public Builder depositedAt(LocalDateTime depositedAt) { this.depositedAt = depositedAt; return this; }
        public Builder refundedAt(LocalDateTime refundedAt) { this.refundedAt = refundedAt; return this; }

        public EmdAccount build() {
            return new EmdAccount(emdId, bidder, lot, amount, razorpayVaId, status, depositedAt, refundedAt);
        }
    }
}
