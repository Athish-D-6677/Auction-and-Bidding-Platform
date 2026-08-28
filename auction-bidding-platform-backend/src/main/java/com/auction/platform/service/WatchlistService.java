package com.auction.platform.service;

import com.auction.platform.dto.LotDTOs;

import java.util.List;
import java.util.UUID;

public interface WatchlistService {
    void addToWatchlist(UUID bidderUserId, UUID lotId);
    void removeFromWatchlist(UUID bidderUserId, UUID lotId);
    List<LotDTOs.LotResponse> getBidderWatchlist(UUID bidderUserId);
    Boolean isWatchlisted(UUID bidderUserId, UUID lotId);
}
