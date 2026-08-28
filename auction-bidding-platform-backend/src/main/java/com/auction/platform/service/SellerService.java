package com.auction.platform.service;

import com.auction.platform.dto.SellerDTOs;
import com.auction.platform.model.enums.KycStatus;

import java.util.List;
import java.util.UUID;

public interface SellerService {
    SellerDTOs.SellerResponse registerSeller(UUID userId, SellerDTOs.SellerRegisterRequest request);
    SellerDTOs.SellerResponse updateKycStatus(UUID sellerId, KycStatus status);
    SellerDTOs.SellerResponse getSellerById(UUID sellerId);
    SellerDTOs.SellerResponse getSellerByUserId(UUID userId);
    List<SellerDTOs.SellerResponse> getAllSellers();
}
