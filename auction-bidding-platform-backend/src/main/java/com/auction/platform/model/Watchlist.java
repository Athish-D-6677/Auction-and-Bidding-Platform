package com.auction.platform.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "watchlist", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"bidder_id", "lot_id"})
})
public class Watchlist {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "watchlist_id", updatable = false, nullable = false)
    private UUID watchlistId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bidder_id", nullable = false)
    private User bidder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @Column(name = "added_at", nullable = false, updatable = false)
    private LocalDateTime addedAt;

    public Watchlist() {}

    public Watchlist(UUID watchlistId, User bidder, Lot lot, LocalDateTime addedAt) {
        this.watchlistId = watchlistId;
        this.bidder = bidder;
        this.lot = lot;
        this.addedAt = addedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (addedAt == null) addedAt = LocalDateTime.now();
    }

    public UUID getWatchlistId() { return watchlistId; }
    public void setWatchlistId(UUID watchlistId) { this.watchlistId = watchlistId; }

    public User getBidder() { return bidder; }
    public void setBidder(User bidder) { this.bidder = bidder; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public LocalDateTime getAddedAt() { return addedAt; }
    public void setAddedAt(LocalDateTime addedAt) { this.addedAt = addedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID watchlistId;
        private User bidder;
        private Lot lot;
        private LocalDateTime addedAt;

        public Builder watchlistId(UUID watchlistId) { this.watchlistId = watchlistId; return this; }
        public Builder bidder(User bidder) { this.bidder = bidder; return this; }
        public Builder lot(Lot lot) { this.lot = lot; return this; }
        public Builder addedAt(LocalDateTime addedAt) { this.addedAt = addedAt; return this; }

        public Watchlist build() {
            return new Watchlist(watchlistId, bidder, lot, addedAt);
        }
    }
}
