package com.auction.platform.service;

import com.auction.platform.dto.LotDTOs;
import com.auction.platform.model.enums.AuctionType;
import com.auction.platform.model.enums.LotStatus;

import java.util.List;
import java.util.UUID;

public interface LotService {
    LotDTOs.LotResponse createLot(UUID sellerUserId, LotDTOs.CreateLotRequest request);
    LotDTOs.LotResponse updateLot(UUID lotId, LotDTOs.CreateLotRequest request);
    LotDTOs.LotResponse getLotById(UUID lotId);
    List<LotDTOs.LotResponse> getAllLots();
    List<LotDTOs.LotResponse> filterLots(String categoryId, AuctionType auctionType, LotStatus status);
    LotDTOs.LotResponse approveLot(UUID lotId);
    LotDTOs.LotResponse closeAuction(UUID lotId);
}
