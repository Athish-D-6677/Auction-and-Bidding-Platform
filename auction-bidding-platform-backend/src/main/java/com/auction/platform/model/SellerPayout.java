package com.auction.platform.model;

import com.auction.platform.model.enums.PayoutStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "seller_payouts")
public class SellerPayout {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "payout_id", updatable = false, nullable = false)
    private UUID payoutId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller seller;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @Column(name = "hammer_price", nullable = false)
    private BigDecimal hammerPrice;

    private BigDecimal commission;

    @Column(name = "commission_gst")
    private BigDecimal commissionGst;

    private BigDecimal tds;

    @Column(name = "net_payout", nullable = false)
    private BigDecimal netPayout;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PayoutStatus status;

    private String utr;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    public SellerPayout() {}

    public SellerPayout(UUID payoutId, Seller seller, Lot lot, BigDecimal hammerPrice, BigDecimal commission, BigDecimal commissionGst, BigDecimal tds, BigDecimal netPayout, PayoutStatus status, String utr, LocalDateTime paidAt) {
        this.payoutId = payoutId;
        this.seller = seller;
        this.lot = lot;
        this.hammerPrice = hammerPrice;
        this.commission = commission;
        this.commissionGst = commissionGst;
        this.tds = tds;
        this.netPayout = netPayout;
        this.status = status;
        this.utr = utr;
        this.paidAt = paidAt;
    }

    @PrePersist
    protected void onCreate() {
        if (status == null) status = PayoutStatus.PENDING;
    }

    public UUID getPayoutId() { return payoutId; }
    public void setPayoutId(UUID payoutId) { this.payoutId = payoutId; }

    public Seller getSeller() { return seller; }
    public void setSeller(Seller seller) { this.seller = seller; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public BigDecimal getHammerPrice() { return hammerPrice; }
    public void setHammerPrice(BigDecimal hammerPrice) { this.hammerPrice = hammerPrice; }

    public BigDecimal getCommission() { return commission; }
    public void setCommission(BigDecimal commission) { this.commission = commission; }

    public BigDecimal getCommissionGst() { return commissionGst; }
    public void setCommissionGst(BigDecimal commissionGst) { this.commissionGst = commissionGst; }

    public BigDecimal getTds() { return tds; }
    public void setTds(BigDecimal tds) { this.tds = tds; }

    public BigDecimal getNetPayout() { return netPayout; }
    public void setNetPayout(BigDecimal netPayout) { this.netPayout = netPayout; }

    public PayoutStatus getStatus() { return status; }
    public void setStatus(PayoutStatus status) { this.status = status; }

    public String getUtr() { return utr; }
    public void setUtr(String utr) { this.utr = utr; }

    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID payoutId;
        private Seller seller;
        private Lot lot;
        private BigDecimal hammerPrice;
        private BigDecimal commission;
        private BigDecimal commissionGst;
        private BigDecimal tds;
        private BigDecimal netPayout;
        private PayoutStatus status;
        private String utr;
        private LocalDateTime paidAt;

        public Builder payoutId(UUID payoutId) { this.payoutId = payoutId; return this; }
        public Builder seller(Seller seller) { this.seller = seller; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder hammerPrice(BigDecimal hammerPrice) { this.hammerPrice = hammerPrice; return this; }
        public Builder commission(BigDecimal commission) { this.commission = commission; return this; }
        public Builder commissionGst(BigDecimal commissionGst) { this.commissionGst = commissionGst; return this; }
        public Builder tds(BigDecimal tds) { this.tds = tds; return this; }
        public Builder netPayout(BigDecimal netPayout) { this.netPayout = netPayout; return this; }
        public Builder status(PayoutStatus status) { this.status = status; return this; }
        public Builder utr(String utr) { this.utr = utr; return this; }
        public Builder paidAt(LocalDateTime paidAt) { this.paidAt = paidAt; return this; }

        public SellerPayout build() {
            return new SellerPayout(payoutId, seller, lot, hammerPrice, commission, commissionGst, tds, netPayout, status, utr, paidAt);
        }
    }
}
