package com.auction.platform.service;

import com.auction.platform.dto.RfqDTOs;

import java.util.List;
import java.util.UUID;

public interface RfqService {
    RfqDTOs.RfqResponse createRfq(UUID buyerUserId, RfqDTOs.CreateRfqRequest request);
    List<RfqDTOs.RfqResponse> getOpenRfqs();
    RfqDTOs.RfqResponse getRfqById(UUID rfqId);
    RfqDTOs.RfqResponse closeRfq(UUID rfqId);
}
