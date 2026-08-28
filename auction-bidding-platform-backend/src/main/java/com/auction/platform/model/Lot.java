package com.auction.platform.model;

import com.auction.platform.model.enums.AuctionType;
import com.auction.platform.model.enums.ItemCondition;
import com.auction.platform.model.enums.LotStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "lots")
public class Lot {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "lot_id", updatable = false, nullable = false)
    private UUID lotId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller seller;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "category_id")
    private String categoryId;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_condition")
    private ItemCondition itemCondition;

    @Enumerated(EnumType.STRING)
    @Column(name = "auction_type", nullable = false)
    private AuctionType auctionType;

    @Column(name = "starting_bid", nullable = false)
    private BigDecimal startingBid;

    @Column(name = "reserve_price")
    private BigDecimal reservePrice;

    @Column(name = "emd_required")
    private BigDecimal emdRequired;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LotStatus status;

    @Column(name = "start_at")
    private LocalDateTime startAt;

    @Column(name = "end_at")
    private LocalDateTime endAt;

    @Column(name = "current_highest_bid")
    private BigDecimal currentHighestBid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "winner_id")
    private User winner;

    @Column(name = "extension_count")
    private Integer extensionCount;

    public Lot() {}

    public Lot(UUID lotId, Seller seller, String title, String description, String categoryId, ItemCondition itemCondition, AuctionType auctionType, BigDecimal startingBid, BigDecimal reservePrice, BigDecimal emdRequired, LotStatus status, LocalDateTime startAt, LocalDateTime endAt, BigDecimal currentHighestBid, User winner, Integer extensionCount) {
        this.lotId = lotId;
        this.seller = seller;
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
        this.winner = winner;
        this.extensionCount = extensionCount;
    }

    @PrePersist
    protected void onCreate() {
        if (status == null) status = LotStatus.DRAFT;
        if (currentHighestBid == null) currentHighestBid = startingBid != null ? startingBid : BigDecimal.ZERO;
        if (extensionCount == null) extensionCount = 0;
    }

    public UUID getLotId() { return lotId; }
    public void setLotId(UUID lotId) { this.lotId = lotId; }

    public Seller getSeller() { return seller; }
    public void setSeller(Seller seller) { this.seller = seller; }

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

    public User getWinner() { return winner; }
    public void setWinner(User winner) { this.winner = winner; }

    public Integer getExtensionCount() { return extensionCount; }
    public void setExtensionCount(Integer extensionCount) { this.extensionCount = extensionCount; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID lotId;
        private Seller seller;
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
        private User winner;
        private Integer extensionCount;

        public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
        public Builder seller(Seller seller) { this.seller = seller; return this; }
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
        public Builder winner(User winner) { this.winner = winner; return this; }
        public Builder extensionCount(Integer extensionCount) { this.extensionCount = extensionCount; return this; }

        public Lot build() {
            return new Lot(lotId, seller, title, description, categoryId, itemCondition, auctionType, startingBid, reservePrice, emdRequired, status, startAt, endAt, currentHighestBid, winner, extensionCount);
        }
    }
}
