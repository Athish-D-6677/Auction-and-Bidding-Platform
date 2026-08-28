package com.auction.platform.service;

import com.auction.platform.dto.LiveAuctionDTOs;
import com.auction.platform.model.enums.LiveSessionStatus;

import java.util.List;
import java.util.UUID;

public interface LiveAuctionService {
    LiveAuctionDTOs.LiveAuctionResponse createSession(UUID auctioneerUserId, LiveAuctionDTOs.CreateLiveSessionRequest request);
    LiveAuctionDTOs.LiveAuctionResponse updateStatus(UUID sessionId, LiveSessionStatus status);
    LiveAuctionDTOs.LiveAuctionResponse advanceLot(UUID sessionId, Integer nextLotIndex);
    LiveAuctionDTOs.LiveAuctionResponse updateAttendeeCount(UUID sessionId, Integer count);
    LiveAuctionDTOs.LiveAuctionResponse getSessionByLotId(UUID lotId);
    List<LiveAuctionDTOs.LiveAuctionResponse> getActiveSessions();
}
