package com.auction.platform.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ProxyBidDTOs {

    public static class CreateProxyBidRequest {
        @NotNull(message = "Lot ID is required")
        private UUID lotId;

        @NotNull(message = "Max amount is required")
        @Positive(message = "Max amount must be positive")
        private BigDecimal maxAmount;

        public CreateProxyBidRequest() {}

        public CreateProxyBidRequest(UUID lotId, BigDecimal maxAmount) {
            this.lotId = lotId;
            this.maxAmount = maxAmount;
        }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public BigDecimal getMaxAmount() { return maxAmount; }
        public void setMaxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID lotId;
            private BigDecimal maxAmount;

            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder maxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; return this; }

            public CreateProxyBidRequest build() {
                return new CreateProxyBidRequest(lotId, maxAmount);
            }
        }
    }

    public static class ProxyBidResponse {
        private UUID proxyId;
        private UUID lotId;
        private String lotTitle;
        private UUID bidderId;
        private BigDecimal maxAmount;
        private Boolean isActive;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public ProxyBidResponse() {}

        public ProxyBidResponse(UUID proxyId, UUID lotId, String lotTitle, UUID bidderId, BigDecimal maxAmount, Boolean isActive, LocalDateTime createdAt, LocalDateTime updatedAt) {
            this.proxyId = proxyId;
            this.lotId = lotId;
            this.lotTitle = lotTitle;
            this.bidderId = bidderId;
            this.maxAmount = maxAmount;
            this.isActive = isActive;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }

        public UUID getProxyId() { return proxyId; }
        public void setProxyId(UUID proxyId) { this.proxyId = proxyId; }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public String getLotTitle() { return lotTitle; }
        public void setLotTitle(String lotTitle) { this.lotTitle = lotTitle; }

        public UUID getBidderId() { return bidderId; }
        public void setBidderId(UUID bidderId) { this.bidderId = bidderId; }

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
            private UUID lotId;
            private String lotTitle;
            private UUID bidderId;
            private BigDecimal maxAmount;
            private Boolean isActive;
            private LocalDateTime createdAt;
            private LocalDateTime updatedAt;

            public Builder proxyId(UUID proxyId) { this.proxyId = proxyId; return this; }
            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder lotTitle(String lotTitle) { this.lotTitle = lotTitle; return this; }
            public Builder bidderId(UUID bidderId) { this.bidderId = bidderId; return this; }
            public Builder maxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; return this; }
            public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }
            public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
            public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

            public ProxyBidResponse build() {
                return new ProxyBidResponse(proxyId, lotId, lotTitle, bidderId, maxAmount, isActive, createdAt, updatedAt);
            }
        }
    }
}
