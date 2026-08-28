package com.auction.platform.dto;

import com.auction.platform.model.enums.EmdStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class EmdDTOs {

    public static class DepositEmdRequest {
        private UUID lotId;

        @NotNull(message = "EMD Amount is required")
        @Positive(message = "EMD Amount must be positive")
        private BigDecimal amount;

        public DepositEmdRequest() {}

        public DepositEmdRequest(UUID lotId, BigDecimal amount) {
            this.lotId = lotId;
            this.amount = amount;
        }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID lotId;
            private BigDecimal amount;

            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder amount(BigDecimal amount) { this.amount = amount; return this; }

            public DepositEmdRequest build() {
                return new DepositEmdRequest(lotId, amount);
            }
        }
    }

    public static class EmdResponse {
        private UUID emdId;
        private UUID bidderId;
        private UUID lotId;
        private BigDecimal amount;
        private String razorpayVaId;
        private EmdStatus status;
        private LocalDateTime depositedAt;
        private LocalDateTime refundedAt;

        public EmdResponse() {}

        public EmdResponse(UUID emdId, UUID bidderId, UUID lotId, BigDecimal amount, String razorpayVaId, EmdStatus status, LocalDateTime depositedAt, LocalDateTime refundedAt) {
            this.emdId = emdId;
            this.bidderId = bidderId;
            this.lotId = lotId;
            this.amount = amount;
            this.razorpayVaId = razorpayVaId;
            this.status = status;
            this.depositedAt = depositedAt;
            this.refundedAt = refundedAt;
        }

        public UUID getEmdId() { return emdId; }
        public void setEmdId(UUID emdId) { this.emdId = emdId; }

        public UUID getBidderId() { return bidderId; }
        public void setBidderId(UUID bidderId) { this.bidderId = bidderId; }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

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
            private UUID bidderId;
            private UUID lotId;
            private BigDecimal amount;
            private String razorpayVaId;
            private EmdStatus status;
            private LocalDateTime depositedAt;
            private LocalDateTime refundedAt;

            public Builder emdId(UUID emdId) { this.emdId = emdId; return this; }
            public Builder bidderId(UUID bidderId) { this.bidderId = bidderId; return this; }
            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
            public Builder razorpayVaId(String razorpayVaId) { this.razorpayVaId = razorpayVaId; return this; }
            public Builder status(EmdStatus status) { this.status = status; return this; }
            public Builder depositedAt(LocalDateTime depositedAt) { this.depositedAt = depositedAt; return this; }
            public Builder refundedAt(LocalDateTime refundedAt) { this.refundedAt = refundedAt; return this; }

            public EmdResponse build() {
                return new EmdResponse(emdId, bidderId, lotId, amount, razorpayVaId, status, depositedAt, refundedAt);
            }
        }
    }
}
