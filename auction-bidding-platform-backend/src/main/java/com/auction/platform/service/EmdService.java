package com.auction.platform.service;

import com.auction.platform.dto.EmdDTOs;

import java.util.List;
import java.util.UUID;

public interface EmdService {
    EmdDTOs.EmdResponse depositEmd(UUID bidderUserId, EmdDTOs.DepositEmdRequest request);
    EmdDTOs.EmdResponse confirmEmd(UUID emdId);
    EmdDTOs.EmdResponse refundEmd(UUID emdId);
    Boolean checkQualification(UUID bidderUserId, UUID lotId);
    List<EmdDTOs.EmdResponse> getBidderEmds(UUID bidderUserId);
}
