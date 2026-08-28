package com.auction.platform.service.impl;

import com.auction.platform.dto.ProxyBidDTOs;
import com.auction.platform.exception.ProxyMaxTooLowException;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.Lot;
import com.auction.platform.model.ProxyBid;
import com.auction.platform.model.User;
import com.auction.platform.repository.LotRepository;
import com.auction.platform.repository.ProxyBidRepository;
import com.auction.platform.repository.UserRepository;
import com.auction.platform.service.ProxyBidService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProxyBidServiceImpl implements ProxyBidService {

    private final ProxyBidRepository proxyBidRepository;
    private final LotRepository lotRepository;
    private final UserRepository userRepository;

    public ProxyBidServiceImpl(ProxyBidRepository proxyBidRepository, LotRepository lotRepository, UserRepository userRepository) {
        this.proxyBidRepository = proxyBidRepository;
        this.lotRepository = lotRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public ProxyBidDTOs.ProxyBidResponse setProxyBid(UUID bidderUserId, ProxyBidDTOs.CreateProxyBidRequest request) {
        User bidder = userRepository.findById(bidderUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Bidder user not found: " + bidderUserId));

        Lot lot = lotRepository.findById(request.getLotId())
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + request.getLotId()));

        if (request.getMaxAmount().compareTo(lot.getCurrentHighestBid()) <= 0) {
            throw new ProxyMaxTooLowException("Proxy maximum ₹" + request.getMaxAmount() + " must be greater than current price ₹" + lot.getCurrentHighestBid());
        }

        Optional<ProxyBid> existingOpt = proxyBidRepository.findByLotLotIdAndBidderId(lot.getLotId(), bidderUserId);
        ProxyBid proxyBid;
        if (existingOpt.isPresent()) {
            proxyBid = existingOpt.get();
            proxyBid.setMaxAmount(request.getMaxAmount());
            proxyBid.setIsActive(true);
        } else {
            proxyBid = ProxyBid.builder()
                    .lot(lot)
                    .bidder(bidder)
                    .maxAmount(request.getMaxAmount())
                    .isActive(true)
                    .build();
        }

        proxyBid = proxyBidRepository.save(proxyBid);
        return mapToProxyBidResponse(proxyBid);
    }

    @Override
    @Transactional
    public ProxyBidDTOs.ProxyBidResponse cancelProxyBid(UUID bidderUserId, UUID proxyId) {
        ProxyBid proxyBid = proxyBidRepository.findById(proxyId)
                .orElseThrow(() -> new ResourceNotFoundException("Proxy bid not found: " + proxyId));
        proxyBid.setIsActive(false);
        proxyBid = proxyBidRepository.save(proxyBid);
        return mapToProxyBidResponse(proxyBid);
    }

    @Override
    public List<ProxyBidDTOs.ProxyBidResponse> getBidderProxyBids(UUID bidderUserId) {
        return proxyBidRepository.findByBidderId(bidderUserId).stream()
                .map(this::mapToProxyBidResponse)
                .collect(Collectors.toList());
    }

    private ProxyBidDTOs.ProxyBidResponse mapToProxyBidResponse(ProxyBid pb) {
        return ProxyBidDTOs.ProxyBidResponse.builder()
                .proxyId(pb.getProxyId())
                .lotId(pb.getLot().getLotId())
                .lotTitle(pb.getLot().getTitle())
                .bidderId(pb.getBidder().getId())
                .maxAmount(pb.getMaxAmount())
                .isActive(pb.getIsActive())
                .createdAt(pb.getCreatedAt())
                .updatedAt(pb.getUpdatedAt())
                .build();
    }
}
