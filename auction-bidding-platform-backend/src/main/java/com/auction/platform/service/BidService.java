package com.auction.platform.service;

import com.auction.platform.dto.BidDTOs;

import java.util.List;
import java.util.UUID;

public interface BidService {
    BidDTOs.BidResponse placeBid(UUID bidderUserId, BidDTOs.PlaceBidRequest request);
    List<BidDTOs.BidResponse> getBidHistory(UUID lotId);
    List<BidDTOs.BidResponse> getBidderBids(UUID bidderUserId);
}
