package com.auction.platform.service.impl;

import com.auction.platform.dto.BidDTOs;
import com.auction.platform.exception.BidTooLowException;
import com.auction.platform.exception.EMDNotConfirmedException;
import com.auction.platform.exception.LotClosedException;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.*;
import com.auction.platform.model.enums.BidStatus;
import com.auction.platform.model.enums.LotStatus;
import com.auction.platform.repository.*;
import com.auction.platform.service.BidService;
import com.auction.platform.service.EmdService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BidServiceImpl implements BidService {

    private final BidRepository bidRepository;
    private final LotRepository lotRepository;
    private final UserRepository userRepository;
    private final LotExtensionRepository lotExtensionRepository;
    private final EmdService emdService;
    private final SimpMessagingTemplate messagingTemplate;

    public BidServiceImpl(BidRepository bidRepository, LotRepository lotRepository, UserRepository userRepository, LotExtensionRepository lotExtensionRepository, EmdService emdService, SimpMessagingTemplate messagingTemplate) {
        this.bidRepository = bidRepository;
        this.lotRepository = lotRepository;
        this.userRepository = userRepository;
        this.lotExtensionRepository = lotExtensionRepository;
        this.emdService = emdService;
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    @Transactional
    public BidDTOs.BidResponse placeBid(UUID bidderUserId, BidDTOs.PlaceBidRequest request) {
        User bidder = userRepository.findById(bidderUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Bidder user not found: " + bidderUserId));

        Lot lot = lotRepository.findById(request.getLotId())
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + request.getLotId()));

        LocalDateTime now = LocalDateTime.now();

        if (lot.getStatus() != LotStatus.ACTIVE && lot.getStatus() != LotStatus.EXTENDED) {
            throw new LotClosedException("Lot is not open for bidding (Status: " + lot.getStatus() + ")");
        }
        if (lot.getEndAt() != null && now.isAfter(lot.getEndAt())) {
            lot.setStatus(LotStatus.CLOSED);
            lotRepository.save(lot);
            throw new LotClosedException("Bidding deadline has passed for this lot");
        }

        if (lot.getEmdRequired() != null && lot.getEmdRequired().compareTo(BigDecimal.ZERO) > 0) {
            boolean qualified = emdService.checkQualification(bidderUserId, lot.getLotId());
            if (!qualified) {
                throw new EMDNotConfirmedException("Required EMD deposit of ₹" + lot.getEmdRequired() + " is not confirmed for this lot.");
            }
        }

        BigDecimal minRequired = lot.getCurrentHighestBid().add(BigDecimal.valueOf(100));
        if (request.getAmount().compareTo(minRequired) < 0) {
            throw new BidTooLowException("Bid amount ₹" + request.getAmount() + " is too low. Minimum required bid is ₹" + minRequired);
        }

        List<Bid> existingBids = bidRepository.findByLotLotIdOrderByBidAtDesc(lot.getLotId());
        for (Bid b : existingBids) {
            if (b.getStatus() == BidStatus.ACTIVE) {
                b.setStatus(BidStatus.OUTBID);
                bidRepository.save(b);
            }
        }

        if (lot.getEndAt() != null) {
            long secondsRemaining = Duration.between(now, lot.getEndAt()).getSeconds();
            if (secondsRemaining > 0 && secondsRemaining <= 180 && lot.getExtensionCount() < 3) {
                int newExtNo = lot.getExtensionCount() + 1;
                LocalDateTime oldEndAt = lot.getEndAt();
                LocalDateTime newEndAt = oldEndAt.plusMinutes(3);

                lot.setEndAt(newEndAt);
                lot.setStatus(LotStatus.EXTENDED);
                lot.setExtensionCount(newExtNo);

                LotExtension extLog = LotExtension.builder()
                        .lot(lot)
                        .extensionNumber(newExtNo)
                        .originalEndAt(oldEndAt)
                        .newEndAt(newEndAt)
                        .build();
                lotExtensionRepository.save(extLog);
            }
        }

        Bid bid = Bid.builder()
                .lot(lot)
                .bidder(bidder)
                .amount(request.getAmount())
                .isProxy(request.getIsProxy() != null ? request.getIsProxy() : false)
                .proxyMax(request.getProxyMax())
                .bidAt(now)
                .ipAddress(request.getIpAddress())
                .deviceFingerprint(request.getDeviceFingerprint())
                .status(BidStatus.ACTIVE)
                .build();

        bid = bidRepository.save(bid);

        lot.setCurrentHighestBid(request.getAmount());
        lotRepository.save(lot);

        BidDTOs.BidResponse response = mapToBidResponse(bid);

        try {
            messagingTemplate.convertAndSend("/topic/lots/" + lot.getLotId() + "/bids", response);
        } catch (Exception e) {
            // WS fallback
        }

        return response;
    }

    @Override
    public List<BidDTOs.BidResponse> getBidHistory(UUID lotId) {
        return bidRepository.findByLotLotIdOrderByBidAtDesc(lotId).stream()
                .map(this::mapToBidResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BidDTOs.BidResponse> getBidderBids(UUID bidderUserId) {
        return bidRepository.findByBidderId(bidderUserId).stream()
                .map(this::mapToBidResponse)
                .collect(Collectors.toList());
    }

    private BidDTOs.BidResponse mapToBidResponse(Bid bid) {
        return BidDTOs.BidResponse.builder()
                .bidId(bid.getBidId())
                .lotId(bid.getLot().getLotId())
                .bidderId(bid.getBidder().getId())
                .bidderName(bid.getBidder().getName())
                .amount(bid.getAmount())
                .isProxy(bid.getIsProxy())
                .proxyMax(bid.getProxyMax())
                .bidAt(bid.getBidAt())
                .status(bid.getStatus())
                .build();
    }
}
