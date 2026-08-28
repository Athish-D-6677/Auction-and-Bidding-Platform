package com.auction.platform.dto;

import com.auction.platform.model.enums.AuctionType;
import com.auction.platform.model.enums.ItemCondition;
import com.auction.platform.model.enums.LotStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class LotDTOs {

    public static class CreateLotRequest {
        @NotBlank(message = "Title is required")
        private String title;

        private String description;
        private String categoryId;
        private ItemCondition itemCondition;

        @NotNull(message = "Auction type is required")
        private AuctionType auctionType;

        @NotNull(message = "Starting bid is required")
        @Positive(message = "Starting bid must be greater than zero")
        private BigDecimal startingBid;

        private BigDecimal reservePrice;
        private BigDecimal emdRequired;
        private LocalDateTime startAt;
        private LocalDateTime endAt;

        public CreateLotRequest() {}

        public CreateLotRequest(String title, String description, String categoryId, ItemCondition itemCondition, AuctionType auctionType, BigDecimal startingBid, BigDecimal reservePrice, BigDecimal emdRequired, LocalDateTime startAt, LocalDateTime endAt) {
            this.title = title;
            this.description = description;
            this.categoryId = categoryId;
            this.itemCondition = itemCondition;
            this.auctionType = auctionType;
            this.startingBid = startingBid;
            this.reservePrice = reservePrice;
            this.emdRequired = emdRequired;
            this.startAt = startAt;
            this.endAt = endAt;
        }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getCategoryId() { return categoryId; }
        public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

        public ItemCondition getItemCondition() { return itemCondition; }
        public void setItemCondition(ItemCondition itemCondition) { this.itemCondition = itemCondition; }

        public AuctionType getAuctionType() { return auctionType; }
        public void setAuctionType(AuctionType auctionType) { this.auctionType = auctionType; }

        public BigDecimal getStartingBid() { return startingBid; }
        public void setStartingBid(BigDecimal startingBid) { this.startingBid = startingBid; }

        public BigDecimal getReservePrice() { return reservePrice; }
        public void setReservePrice(BigDecimal reservePrice) { this.reservePrice = reservePrice; }

        public BigDecimal getEmdRequired() { return emdRequired; }
        public void setEmdRequired(BigDecimal emdRequired) { this.emdRequired = emdRequired; }

        public LocalDateTime getStartAt() { return startAt; }
        public void setStartAt(LocalDateTime startAt) { this.startAt = startAt; }

        public LocalDateTime getEndAt() { return endAt; }
        public void setEndAt(LocalDateTime endAt) { this.endAt = endAt; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String title;
            private String description;
            private String categoryId;
            private ItemCondition itemCondition;
            private AuctionType auctionType;
            private BigDecimal startingBid;
            private BigDecimal reservePrice;
            private BigDecimal emdRequired;
            private LocalDateTime startAt;
            private LocalDateTime endAt;

            public Builder title(String title) { this.title = title; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder categoryId(String categoryId) { this.categoryId = categoryId; return this; }
            public Builder itemCondition(ItemCondition itemCondition) { this.itemCondition = itemCondition; return this; }
            public Builder auctionType(AuctionType auctionType) { this.auctionType = auctionType; return this; }
            public Builder startingBid(BigDecimal startingBid) { this.startingBid = startingBid; return this; }
            public Builder reservePrice(BigDecimal reservePrice) { this.reservePrice = reservePrice; return this; }
            public Builder emdRequired(BigDecimal emdRequired) { this.emdRequired = emdRequired; return this; }
            public Builder startAt(LocalDateTime startAt) { this.startAt = startAt; return this; }
            public Builder endAt(LocalDateTime endAt) { this.endAt = endAt; return this; }

            public CreateLotRequest build() {
                return new CreateLotRequest(title, description, categoryId, itemCondition, auctionType, startingBid, reservePrice, emdRequired, startAt, endAt);
            }
        }
    }

    public static class LotResponse {
        private UUID lotId;
        private UUID sellerId;
        private String sellerBusinessName;
        private String title;
        private String description;
        private String categoryId;
        private ItemCondition itemCondition;
        private AuctionType auctionType;
        private BigDecimal startingBid;
        private BigDecimal reservePrice;
        private BigDecimal emdRequired;
        private LotStatus status;
        private LocalDateTime startAt;
        private LocalDateTime endAt;
        private BigDecimal currentHighestBid;
        private UUID winnerId;
        private String winnerName;
        private Integer extensionCount;

        public LotResponse() {}

        public LotResponse(UUID lotId, UUID sellerId, String sellerBusinessName, String title, String description, String categoryId, ItemCondition itemCondition, AuctionType auctionType, BigDecimal startingBid, BigDecimal reservePrice, BigDecimal emdRequired, LotStatus status, LocalDateTime startAt, LocalDateTime endAt, BigDecimal currentHighestBid, UUID winnerId, String winnerName, Integer extensionCount) {
            this.lotId = lotId;
            this.sellerId = sellerId;
            this.sellerBusinessName = sellerBusinessName;
            this.title = title;
            this.description = description;
            this.categoryId = categoryId;
            this.itemCondition = itemCondition;
            this.auctionType = auctionType;
            this.startingBid = startingBid;
            this.reservePrice = reservePrice;
            this.emdRequired = emdRequired;
            this.status = status;
            this.startAt = startAt;
            this.endAt = endAt;
            this.currentHighestBid = currentHighestBid;
            this.winnerId = winnerId;
            this.winnerName = winnerName;
            this.extensionCount = extensionCount;
        }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public UUID getSellerId() { return sellerId; }
        public void setSellerId(UUID sellerId) { this.sellerId = sellerId; }

        public String getSellerBusinessName() { return sellerBusinessName; }
        public void setSellerBusinessName(String sellerBusinessName) { this.sellerBusinessName = sellerBusinessName; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getCategoryId() { return categoryId; }
        public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

        public ItemCondition getItemCondition() { return itemCondition; }
        public void setItemCondition(ItemCondition itemCondition) { this.itemCondition = itemCondition; }

        public AuctionType getAuctionType() { return auctionType; }
        public void setAuctionType(AuctionType auctionType) { this.auctionType = auctionType; }

        public BigDecimal getStartingBid() { return startingBid; }
        public void setStartingBid(BigDecimal startingBid) { this.startingBid = startingBid; }

        public BigDecimal getReservePrice() { return reservePrice; }
        public void setReservePrice(BigDecimal reservePrice) { this.reservePrice = reservePrice; }

        public BigDecimal getEmdRequired() { return emdRequired; }
        public void setEmdRequired(BigDecimal emdRequired) { this.emdRequired = emdRequired; }

        public LotStatus getStatus() { return status; }
        public void setStatus(LotStatus status) { this.status = status; }

        public LocalDateTime getStartAt() { return startAt; }
        public void setStartAt(LocalDateTime startAt) { this.startAt = startAt; }

        public LocalDateTime getEndAt() { return endAt; }
        public void setEndAt(LocalDateTime endAt) { this.endAt = endAt; }

        public BigDecimal getCurrentHighestBid() { return currentHighestBid; }
        public void setCurrentHighestBid(BigDecimal currentHighestBid) { this.currentHighestBid = currentHighestBid; }

        public UUID getWinnerId() { return winnerId; }
        public void setWinnerId(UUID winnerId) { this.winnerId = winnerId; }

        public String getWinnerName() { return winnerName; }
        public void setWinnerName(String winnerName) { this.winnerName = winnerName; }

        public Integer getExtensionCount() { return extensionCount; }
        public void setExtensionCount(Integer extensionCount) { this.extensionCount = extensionCount; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID lotId;
            private UUID sellerId;
            private String sellerBusinessName;
            private String title;
            private String description;
            private String categoryId;
            private ItemCondition itemCondition;
            private AuctionType auctionType;
            private BigDecimal startingBid;
            private BigDecimal reservePrice;
            private BigDecimal emdRequired;
            private LotStatus status;
            private LocalDateTime startAt;
            private LocalDateTime endAt;
            private BigDecimal currentHighestBid;
            private UUID winnerId;
            private String winnerName;
            private Integer extensionCount;

            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder sellerId(UUID sellerId) { this.sellerId = sellerId; return this; }
            public Builder sellerBusinessName(String sellerBusinessName) { this.sellerBusinessName = sellerBusinessName; return this; }
            public Builder title(String title) { this.title = title; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder categoryId(String categoryId) { this.categoryId = categoryId; return this; }
            public Builder itemCondition(ItemCondition itemCondition) { this.itemCondition = itemCondition; return this; }
            public Builder auctionType(AuctionType auctionType) { this.auctionType = auctionType; return this; }
            public Builder startingBid(BigDecimal startingBid) { this.startingBid = startingBid; return this; }
            public Builder reservePrice(BigDecimal reservePrice) { this.reservePrice = reservePrice; return this; }
            public Builder emdRequired(BigDecimal emdRequired) { this.emdRequired = emdRequired; return this; }
            public Builder status(LotStatus status) { this.status = status; return this; }
            public Builder startAt(LocalDateTime startAt) { this.startAt = startAt; return this; }
            public Builder endAt(LocalDateTime endAt) { this.endAt = endAt; return this; }
            public Builder currentHighestBid(BigDecimal currentHighestBid) { this.currentHighestBid = currentHighestBid; return this; }
            public Builder winnerId(UUID winnerId) { this.winnerId = winnerId; return this; }
            public Builder winnerName(String winnerName) { this.winnerName = winnerName; return this; }
            public Builder extensionCount(Integer extensionCount) { this.extensionCount = extensionCount; return this; }

            public LotResponse build() {
                return new LotResponse(lotId, sellerId, sellerBusinessName, title, description, categoryId, itemCondition, auctionType, startingBid, reservePrice, emdRequired, status, startAt, endAt, currentHighestBid, winnerId, winnerName, extensionCount);
            }
        }
    }
}
