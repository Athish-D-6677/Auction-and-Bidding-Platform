package com.auction.platform.model;

import com.auction.platform.model.enums.LiveSessionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "live_auctions")
public class LiveAuction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "session_id", updatable = false, nullable = false)
    private UUID sessionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auctioneer_id", nullable = false)
    private User auctioneer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auction_id", nullable = false)
    private Lot auction;

    @Column(name = "current_lot_index")
    private Integer currentLotIndex;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LiveSessionStatus status;

    @Column(name = "attendee_count")
    private Integer attendeeCount;

    @Column(name = "stream_url")
    private String streamUrl;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    public LiveAuction() {}

    public LiveAuction(UUID sessionId, User auctioneer, Lot auction, Integer currentLotIndex, LiveSessionStatus status, Integer attendeeCount, String streamUrl, LocalDateTime startedAt) {
        this.sessionId = sessionId;
        this.auctioneer = auctioneer;
        this.auction = auction;
        this.currentLotIndex = currentLotIndex;
        this.status = status;
        this.attendeeCount = attendeeCount;
        this.streamUrl = streamUrl;
        this.startedAt = startedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (status == null) status = LiveSessionStatus.SCHEDULED;
        if (currentLotIndex == null) currentLotIndex = 0;
        if (attendeeCount == null) attendeeCount = 0;
    }

    public UUID getSessionId() { return sessionId; }
    public void setSessionId(UUID sessionId) { this.sessionId = sessionId; }

    public User getAuctioneer() { return auctioneer; }
    public void setAuctioneer(User auctioneer) { this.auctioneer = auctioneer; }

    public Lot getAuction() { return auction; }
    public void setAuction(Lot auction) { this.auction = auction; }

    public Integer getCurrentLotIndex() { return currentLotIndex; }
    public void setCurrentLotIndex(Integer currentLotIndex) { this.currentLotIndex = currentLotIndex; }

    public LiveSessionStatus getStatus() { return status; }
    public void setStatus(LiveSessionStatus status) { this.status = status; }

    public Integer getAttendeeCount() { return attendeeCount; }
    public void setAttendeeCount(Integer attendeeCount) { this.attendeeCount = attendeeCount; }

    public String getStreamUrl() { return streamUrl; }
    public void setStreamUrl(String streamUrl) { this.streamUrl = streamUrl; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID sessionId;
        private User auctioneer;
        private Lot auction;
        private Integer currentLotIndex;
        private LiveSessionStatus status;
        private Integer attendeeCount;
        private String streamUrl;
        private LocalDateTime startedAt;

        public Builder sessionId(UUID sessionId) { this.sessionId = sessionId; return this; }
        public Builder auctioneer(User auctioneer) { this.auctioneer = auctioneer; return this; }
        public Builder auction(Lot auction) { this.auction = auction; return this; }
        public Builder currentLotIndex(Integer currentLotIndex) { this.currentLotIndex = currentLotIndex; return this; }
        public Builder status(LiveSessionStatus status) { this.status = status; return this; }
        public Builder attendeeCount(Integer attendeeCount) { this.attendeeCount = attendeeCount; return this; }
        public Builder streamUrl(String streamUrl) { this.streamUrl = streamUrl; return this; }
        public Builder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }

        public LiveAuction build() {
            return new LiveAuction(sessionId, auctioneer, auction, currentLotIndex, status, attendeeCount, streamUrl, startedAt);
        }
    }
}
