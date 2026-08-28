package com.auction.platform.model;

import com.auction.platform.model.enums.PaymentStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "auction_payments")
public class AuctionPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "payment_id", updatable = false, nullable = false)
    private UUID paymentId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "winner_id", nullable = false)
    private User winner;

    @Column(name = "hammer_price", nullable = false)
    private BigDecimal hammerPrice;

    @Column(name = "buyers_premium")
    private BigDecimal buyersPremium;

    @Column(name = "buyers_premium_gst")
    private BigDecimal buyersPremiumGst;

    @Column(name = "total_payable", nullable = false)
    private BigDecimal totalPayable;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    public AuctionPayment() {}

    public AuctionPayment(UUID paymentId, Lot lot, User winner, BigDecimal hammerPrice, BigDecimal buyersPremium, BigDecimal buyersPremiumGst, BigDecimal totalPayable, PaymentStatus status, LocalDateTime paidAt) {
        this.paymentId = paymentId;
        this.lot = lot;
        this.winner = winner;
        this.hammerPrice = hammerPrice;
        this.buyersPremium = buyersPremium;
        this.buyersPremiumGst = buyersPremiumGst;
        this.totalPayable = totalPayable;
        this.status = status;
        this.paidAt = paidAt;
    }

    @PrePersist
    protected void onCreate() {
        if (status == null) status = PaymentStatus.PENDING;
    }

    public UUID getPaymentId() { return paymentId; }
    public void setPaymentId(UUID paymentId) { this.paymentId = paymentId; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public User getWinner() { return winner; }
    public void setWinner(User winner) { this.winner = winner; }

    public BigDecimal getHammerPrice() { return hammerPrice; }
    public void setHammerPrice(BigDecimal hammerPrice) { this.hammerPrice = hammerPrice; }

    public BigDecimal getBuyersPremium() { return buyersPremium; }
    public void setBuyersPremium(BigDecimal buyersPremium) { this.buyersPremium = buyersPremium; }

    public BigDecimal getBuyersPremiumGst() { return buyersPremiumGst; }
    public void setBuyersPremiumGst(BigDecimal buyersPremiumGst) { this.buyersPremiumGst = buyersPremiumGst; }

    public BigDecimal getTotalPayable() { return totalPayable; }
    public void setTotalPayable(BigDecimal totalPayable) { this.totalPayable = totalPayable; }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID paymentId;
        private Lot lot;
        private User winner;
        private BigDecimal hammerPrice;
        private BigDecimal buyersPremium;
        private BigDecimal buyersPremiumGst;
        private BigDecimal totalPayable;
        private PaymentStatus status;
        private LocalDateTime paidAt;

        public Builder paymentId(UUID paymentId) { this.paymentId = paymentId; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder winner(User winner) { this.winner = winner; return this; }
        public Builder hammerPrice(BigDecimal hammerPrice) { this.hammerPrice = hammerPrice; return this; }
        public Builder buyersPremium(BigDecimal buyersPremium) { this.buyersPremium = buyersPremium; return this; }
        public Builder buyersPremiumGst(BigDecimal buyersPremiumGst) { this.buyersPremiumGst = buyersPremiumGst; return this; }
        public Builder totalPayable(BigDecimal totalPayable) { this.totalPayable = totalPayable; return this; }
        public Builder status(PaymentStatus status) { this.status = status; return this; }
        public Builder paidAt(LocalDateTime paidAt) { this.paidAt = paidAt; return this; }

        public AuctionPayment build() {
            return new AuctionPayment(paymentId, lot, winner, hammerPrice, buyersPremium, buyersPremiumGst, totalPayable, status, paidAt);
        }
    }
}
