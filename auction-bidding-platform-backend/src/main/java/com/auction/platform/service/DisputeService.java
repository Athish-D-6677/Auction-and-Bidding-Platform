package com.auction.platform.service;

import com.auction.platform.dto.DisputeDTOs;
import com.auction.platform.model.enums.DisputeStatus;

import java.util.List;
import java.util.UUID;

public interface DisputeService {
    DisputeDTOs.DisputeResponse raiseDispute(UUID userId, DisputeDTOs.RaiseDisputeRequest request);
    DisputeDTOs.DisputeResponse sellerRespond(UUID disputeId, String responseText);
    DisputeDTOs.DisputeResponse adminResolve(UUID disputeId, DisputeDTOs.ResolveDisputeRequest request);
    List<DisputeDTOs.DisputeResponse> getDisputesByStatus(DisputeStatus status);
    List<DisputeDTOs.DisputeResponse> getUserDisputes(UUID userId);
}
