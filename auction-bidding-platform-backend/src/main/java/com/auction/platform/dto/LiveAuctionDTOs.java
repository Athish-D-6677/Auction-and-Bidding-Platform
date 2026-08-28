package com.auction.platform.dto;

import com.auction.platform.model.enums.LiveSessionStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public class LiveAuctionDTOs {

    public static class CreateLiveSessionRequest {
        @NotNull(message = "Auction lot ID is required")
        private UUID auctionId;

        private String streamUrl;

        public CreateLiveSessionRequest() {}

        public CreateLiveSessionRequest(UUID auctionId, String streamUrl) {
            this.auctionId = auctionId;
            this.streamUrl = streamUrl;
        }

        public UUID getAuctionId() { return auctionId; }
        public void setAuctionId(UUID auctionId) { this.auctionId = auctionId; }

        public String getStreamUrl() { return streamUrl; }
        public void setStreamUrl(String streamUrl) { this.streamUrl = streamUrl; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID auctionId;
            private String streamUrl;

            public Builder auctionId(UUID auctionId) { this.auctionId = auctionId; return this; }
            public Builder streamUrl(String streamUrl) { this.streamUrl = streamUrl; return this; }

            public CreateLiveSessionRequest build() {
                return new CreateLiveSessionRequest(auctionId, streamUrl);
            }
        }
    }

    public static class LiveAuctionResponse {
        private UUID sessionId;
        private UUID auctioneerId;
        private String auctioneerName;
        private UUID auctionId;
        private String auctionTitle;
        private Integer currentLotIndex;
        private LiveSessionStatus status;
        private Integer attendeeCount;
        private String streamUrl;
        private LocalDateTime startedAt;

        public LiveAuctionResponse() {}

        public LiveAuctionResponse(UUID sessionId, UUID auctioneerId, String auctioneerName, UUID auctionId, String auctionTitle, Integer currentLotIndex, LiveSessionStatus status, Integer attendeeCount, String streamUrl, LocalDateTime startedAt) {
            this.sessionId = sessionId;
            this.auctioneerId = auctioneerId;
            this.auctioneerName = auctioneerName;
            this.auctionId = auctionId;
            this.auctionTitle = auctionTitle;
            this.currentLotIndex = currentLotIndex;
            this.status = status;
            this.attendeeCount = attendeeCount;
            this.streamUrl = streamUrl;
            this.startedAt = startedAt;
        }

        public UUID getSessionId() { return sessionId; }
        public void setSessionId(UUID sessionId) { this.sessionId = sessionId; }

        public UUID getAuctioneerId() { return auctioneerId; }
        public void setAuctioneerId(UUID auctioneerId) { this.auctioneerId = auctioneerId; }

        public String getAuctioneerName() { return auctioneerName; }
        public void setAuctioneerName(String auctioneerName) { this.auctioneerName = auctioneerName; }

        public UUID getAuctionId() { return auctionId; }
        public void setAuctionId(UUID auctionId) { this.auctionId = auctionId; }

        public String getAuctionTitle() { return auctionTitle; }
        public void setAuctionTitle(String auctionTitle) { this.auctionTitle = auctionTitle; }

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
            private UUID auctioneerId;
            private String auctioneerName;
            private UUID auctionId;
            private String auctionTitle;
            private Integer currentLotIndex;
            private LiveSessionStatus status;
            private Integer attendeeCount;
            private String streamUrl;
            private LocalDateTime startedAt;

            public Builder sessionId(UUID sessionId) { this.sessionId = sessionId; return this; }
            public Builder auctioneerId(UUID auctioneerId) { this.auctioneerId = auctioneerId; return this; }
            public Builder auctioneerName(String auctioneerName) { this.auctioneerName = auctioneerName; return this; }
            public Builder auctionId(UUID auctionId) { this.auctionId = auctionId; return this; }
            public Builder auctionTitle(String auctionTitle) { this.auctionTitle = auctionTitle; return this; }
            public Builder currentLotIndex(Integer currentLotIndex) { this.currentLotIndex = currentLotIndex; return this; }
            public Builder status(LiveSessionStatus status) { this.status = status; return this; }
            public Builder attendeeCount(Integer attendeeCount) { this.attendeeCount = attendeeCount; return this; }
            public Builder streamUrl(String streamUrl) { this.streamUrl = streamUrl; return this; }
            public Builder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }

            public LiveAuctionResponse build() {
                return new LiveAuctionResponse(sessionId, auctioneerId, auctioneerName, auctionId, auctionTitle, currentLotIndex, status, attendeeCount, streamUrl, startedAt);
            }
        }
    }
}
