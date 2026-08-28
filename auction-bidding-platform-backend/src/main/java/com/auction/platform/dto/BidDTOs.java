package com.auction.platform.dto;

import com.auction.platform.model.enums.BidStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class BidDTOs {

    public static class PlaceBidRequest {
        @NotNull(message = "Lot ID is required")
        private UUID lotId;

        @NotNull(message = "Bid amount is required")
        @Positive(message = "Bid amount must be positive")
        private BigDecimal amount;

        private Boolean isProxy;
        private BigDecimal proxyMax;
        private String ipAddress;
        private String deviceFingerprint;

        public PlaceBidRequest() {}

        public PlaceBidRequest(UUID lotId, BigDecimal amount, Boolean isProxy, BigDecimal proxyMax, String ipAddress, String deviceFingerprint) {
            this.lotId = lotId;
            this.amount = amount;
            this.isProxy = isProxy;
            this.proxyMax = proxyMax;
            this.ipAddress = ipAddress;
            this.deviceFingerprint = deviceFingerprint;
        }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }

        public Boolean getIsProxy() { return isProxy; }
        public void setIsProxy(Boolean proxy) { isProxy = proxy; }

        public BigDecimal getProxyMax() { return proxyMax; }
        public void setProxyMax(BigDecimal proxyMax) { this.proxyMax = proxyMax; }

        public String getIpAddress() { return ipAddress; }
        public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

        public String getDeviceFingerprint() { return deviceFingerprint; }
        public void setDeviceFingerprint(String deviceFingerprint) { this.deviceFingerprint = deviceFingerprint; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID lotId;
            private BigDecimal amount;
            private Boolean isProxy;
            private BigDecimal proxyMax;
            private String ipAddress;
            private String deviceFingerprint;

            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
            public Builder isProxy(Boolean isProxy) { this.isProxy = isProxy; return this; }
            public Builder proxyMax(BigDecimal proxyMax) { this.proxyMax = proxyMax; return this; }
            public Builder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
            public Builder deviceFingerprint(String deviceFingerprint) { this.deviceFingerprint = deviceFingerprint; return this; }

            public PlaceBidRequest build() {
                return new PlaceBidRequest(lotId, amount, isProxy, proxyMax, ipAddress, deviceFingerprint);
            }
        }
    }

    public static class BidResponse {
        private UUID bidId;
        private UUID lotId;
        private UUID bidderId;
        private String bidderName;
        private BigDecimal amount;
        private Boolean isProxy;
        private BigDecimal proxyMax;
        private LocalDateTime bidAt;
        private BidStatus status;

        public BidResponse() {}

        public BidResponse(UUID bidId, UUID lotId, UUID bidderId, String bidderName, BigDecimal amount, Boolean isProxy, BigDecimal proxyMax, LocalDateTime bidAt, BidStatus status) {
            this.bidId = bidId;
            this.lotId = lotId;
            this.bidderId = bidderId;
            this.bidderName = bidderName;
            this.amount = amount;
            this.isProxy = isProxy;
            this.proxyMax = proxyMax;
            this.bidAt = bidAt;
            this.status = status;
        }

        public UUID getBidId() { return bidId; }
        public void setBidId(UUID bidId) { this.bidId = bidId; }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public UUID getBidderId() { return bidderId; }
        public void setBidderId(UUID bidderId) { this.bidderId = bidderId; }

        public String getBidderName() { return bidderName; }
        public void setBidderName(String bidderName) { this.bidderName = bidderName; }

        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }

        public Boolean getIsProxy() { return isProxy; }
        public void setIsProxy(Boolean proxy) { isProxy = proxy; }

        public BigDecimal getProxyMax() { return proxyMax; }
        public void setProxyMax(BigDecimal proxyMax) { this.proxyMax = proxyMax; }

        public LocalDateTime getBidAt() { return bidAt; }
        public void setBidAt(LocalDateTime bidAt) { this.bidAt = bidAt; }

        public BidStatus getStatus() { return status; }
        public void setStatus(BidStatus status) { this.status = status; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID bidId;
            private UUID lotId;
            private UUID bidderId;
            private String bidderName;
            private BigDecimal amount;
            private Boolean isProxy;
            private BigDecimal proxyMax;
            private LocalDateTime bidAt;
            private BidStatus status;

            public Builder bidId(UUID bidId) { this.bidId = bidId; return this; }
            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder bidderId(UUID bidderId) { this.bidderId = bidderId; return this; }
            public Builder bidderName(String bidderName) { this.bidderName = bidderName; return this; }
            public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
            public Builder isProxy(Boolean isProxy) { this.isProxy = isProxy; return this; }
            public Builder proxyMax(BigDecimal proxyMax) { this.proxyMax = proxyMax; return this; }
            public Builder bidAt(LocalDateTime bidAt) { this.bidAt = bidAt; return this; }
            public Builder status(BidStatus status) { this.status = status; return this; }

            public BidResponse build() {
                return new BidResponse(bidId, lotId, bidderId, bidderName, amount, isProxy, proxyMax, bidAt, status);
            }
        }
    }
}
