package com.auction.platform.service;

import com.auction.platform.dto.ProxyBidDTOs;

import java.util.List;
import java.util.UUID;

public interface ProxyBidService {
    ProxyBidDTOs.ProxyBidResponse setProxyBid(UUID bidderUserId, ProxyBidDTOs.CreateProxyBidRequest request);
    ProxyBidDTOs.ProxyBidResponse cancelProxyBid(UUID bidderUserId, UUID proxyId);
    List<ProxyBidDTOs.ProxyBidResponse> getBidderProxyBids(UUID bidderUserId);
}
