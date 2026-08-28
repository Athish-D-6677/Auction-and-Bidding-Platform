package com.auction.platform.dto;

import com.auction.platform.model.enums.PaymentStatus;
import com.auction.platform.model.enums.PayoutStatus;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class PaymentDTOs {

    public static class ProcessPaymentRequest {
        @NotNull(message = "Lot ID is required")
        private UUID lotId;

        private String paymentMethod;

        public ProcessPaymentRequest() {}

        public ProcessPaymentRequest(UUID lotId, String paymentMethod) {
            this.lotId = lotId;
            this.paymentMethod = paymentMethod;
        }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public String getPaymentMethod() { return paymentMethod; }
        public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID lotId;
            private String paymentMethod;

            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder paymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; return this; }

            public ProcessPaymentRequest build() {
                return new ProcessPaymentRequest(lotId, paymentMethod);
            }
        }
    }

    public static class AuctionPaymentResponse {
        private UUID paymentId;
        private UUID lotId;
        private String lotTitle;
        private UUID winnerId;
        private BigDecimal hammerPrice;
        private BigDecimal buyersPremium;
        private BigDecimal buyersPremiumGst;
        private BigDecimal totalPayable;
        private PaymentStatus status;
        private LocalDateTime paidAt;

        public AuctionPaymentResponse() {}

        public AuctionPaymentResponse(UUID paymentId, UUID lotId, String lotTitle, UUID winnerId, BigDecimal hammerPrice, BigDecimal buyersPremium, BigDecimal buyersPremiumGst, BigDecimal totalPayable, PaymentStatus status, LocalDateTime paidAt) {
            this.paymentId = paymentId;
            this.lotId = lotId;
            this.lotTitle = lotTitle;
            this.winnerId = winnerId;
            this.hammerPrice = hammerPrice;
            this.buyersPremium = buyersPremium;
            this.buyersPremiumGst = buyersPremiumGst;
            this.totalPayable = totalPayable;
            this.status = status;
            this.paidAt = paidAt;
        }

        public UUID getPaymentId() { return paymentId; }
        public void setPaymentId(UUID paymentId) { this.paymentId = paymentId; }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public String getLotTitle() { return lotTitle; }
        public void setLotTitle(String lotTitle) { this.lotTitle = lotTitle; }

        public UUID getWinnerId() { return winnerId; }
        public void setWinnerId(UUID winnerId) { this.winnerId = winnerId; }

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
            private UUID lotId;
            private String lotTitle;
            private UUID winnerId;
            private BigDecimal hammerPrice;
            private BigDecimal buyersPremium;
            private BigDecimal buyersPremiumGst;
            private BigDecimal totalPayable;
            private PaymentStatus status;
            private LocalDateTime paidAt;

            public Builder paymentId(UUID paymentId) { this.paymentId = paymentId; return this; }
            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder lotTitle(String lotTitle) { this.lotTitle = lotTitle; return this; }
            public Builder winnerId(UUID winnerId) { this.winnerId = winnerId; return this; }
            public Builder hammerPrice(BigDecimal hammerPrice) { this.hammerPrice = hammerPrice; return this; }
            public Builder buyersPremium(BigDecimal buyersPremium) { this.buyersPremium = buyersPremium; return this; }
            public Builder buyersPremiumGst(BigDecimal buyersPremiumGst) { this.buyersPremiumGst = buyersPremiumGst; return this; }
            public Builder totalPayable(BigDecimal totalPayable) { this.totalPayable = totalPayable; return this; }
            public Builder status(PaymentStatus status) { this.status = status; return this; }
            public Builder paidAt(LocalDateTime paidAt) { this.paidAt = paidAt; return this; }

            public AuctionPaymentResponse build() {
                return new AuctionPaymentResponse(paymentId, lotId, lotTitle, winnerId, hammerPrice, buyersPremium, buyersPremiumGst, totalPayable, status, paidAt);
            }
        }
    }

    public static class SellerPayoutResponse {
        private UUID payoutId;
        private UUID sellerId;
        private UUID lotId;
        private BigDecimal hammerPrice;
        private BigDecimal commission;
        private BigDecimal commissionGst;
        private BigDecimal tds;
        private BigDecimal netPayout;
        private PayoutStatus status;
        private String utr;
        private LocalDateTime paidAt;

        public SellerPayoutResponse() {}

        public SellerPayoutResponse(UUID payoutId, UUID sellerId, UUID lotId, BigDecimal hammerPrice, BigDecimal commission, BigDecimal commissionGst, BigDecimal tds, BigDecimal netPayout, PayoutStatus status, String utr, LocalDateTime paidAt) {
            this.payoutId = payoutId;
            this.sellerId = sellerId;
            this.lotId = lotId;
            this.hammerPrice = hammerPrice;
            this.commission = commission;
            this.commissionGst = commissionGst;
            this.tds = tds;
            this.netPayout = netPayout;
            this.status = status;
            this.utr = utr;
            this.paidAt = paidAt;
        }

        public UUID getPayoutId() { return payoutId; }
        public void setPayoutId(UUID payoutId) { this.payoutId = payoutId; }

        public UUID getSellerId() { return sellerId; }
        public void setSellerId(UUID sellerId) { this.sellerId = sellerId; }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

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
            private UUID sellerId;
            private UUID lotId;
            private BigDecimal hammerPrice;
            private BigDecimal commission;
            private BigDecimal commissionGst;
            private BigDecimal tds;
            private BigDecimal netPayout;
            private PayoutStatus status;
            private String utr;
            private LocalDateTime paidAt;

            public Builder payoutId(UUID payoutId) { this.payoutId = payoutId; return this; }
            public Builder sellerId(UUID sellerId) { this.sellerId = sellerId; return this; }
            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder hammerPrice(BigDecimal hammerPrice) { this.hammerPrice = hammerPrice; return this; }
            public Builder commission(BigDecimal commission) { this.commission = commission; return this; }
            public Builder commissionGst(BigDecimal commissionGst) { this.commissionGst = commissionGst; return this; }
            public Builder tds(BigDecimal tds) { this.tds = tds; return this; }
            public Builder netPayout(BigDecimal netPayout) { this.netPayout = netPayout; return this; }
            public Builder status(PayoutStatus status) { this.status = status; return this; }
            public Builder utr(String utr) { this.utr = utr; return this; }
            public Builder paidAt(LocalDateTime paidAt) { this.paidAt = paidAt; return this; }

            public SellerPayoutResponse build() {
                return new SellerPayoutResponse(payoutId, sellerId, lotId, hammerPrice, commission, commissionGst, tds, netPayout, status, utr, paidAt);
            }
        }
    }
}
