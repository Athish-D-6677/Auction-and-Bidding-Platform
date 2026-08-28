package com.auction.platform.service.impl;

import com.auction.platform.dto.LiveAuctionDTOs;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.LiveAuction;
import com.auction.platform.model.Lot;
import com.auction.platform.model.User;
import com.auction.platform.model.enums.LiveSessionStatus;
import com.auction.platform.repository.LiveAuctionRepository;
import com.auction.platform.repository.LotRepository;
import com.auction.platform.repository.UserRepository;
import com.auction.platform.service.LiveAuctionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class LiveAuctionServiceImpl implements LiveAuctionService {

    private final LiveAuctionRepository liveAuctionRepository;
    private final LotRepository lotRepository;
    private final UserRepository userRepository;

    public LiveAuctionServiceImpl(LiveAuctionRepository liveAuctionRepository, LotRepository lotRepository, UserRepository userRepository) {
        this.liveAuctionRepository = liveAuctionRepository;
        this.lotRepository = lotRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public LiveAuctionDTOs.LiveAuctionResponse createSession(UUID auctioneerUserId, LiveAuctionDTOs.CreateLiveSessionRequest request) {
        User auctioneer = userRepository.findById(auctioneerUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Auctioneer user not found: " + auctioneerUserId));

        Lot auctionLot = lotRepository.findById(request.getAuctionId())
                .orElseThrow(() -> new ResourceNotFoundException("Auction Lot not found: " + request.getAuctionId()));

        LiveAuction session = liveAuctionRepository.findByAuctionLotId(request.getAuctionId()).orElse(null);
        if (session == null) {
            session = LiveAuction.builder()
                    .auctioneer(auctioneer)
                    .auction(auctionLot)
                    .currentLotIndex(1)
                    .status(LiveSessionStatus.LIVE)
                    .attendeeCount(150)
                    .streamUrl(request.getStreamUrl() != null ? request.getStreamUrl() : "https://stream.bidbazaar.com/live/room-101")
                    .startedAt(LocalDateTime.now())
                    .build();
        } else {
            session.setStatus(LiveSessionStatus.LIVE);
        }

        session = liveAuctionRepository.save(session);
        return mapToLiveResponse(session);
    }

    @Override
    @Transactional
    public LiveAuctionDTOs.LiveAuctionResponse updateStatus(UUID sessionId, LiveSessionStatus status) {
        LiveAuction session = liveAuctionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Live Session not found: " + sessionId));
        session.setStatus(status);
        session = liveAuctionRepository.save(session);
        return mapToLiveResponse(session);
    }

    @Override
    @Transactional
    public LiveAuctionDTOs.LiveAuctionResponse advanceLot(UUID sessionId, Integer nextLotIndex) {
        LiveAuction session = liveAuctionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Live Session not found: " + sessionId));
        session.setCurrentLotIndex(nextLotIndex);
        session = liveAuctionRepository.save(session);
        return mapToLiveResponse(session);
    }

    @Override
    @Transactional
    public LiveAuctionDTOs.LiveAuctionResponse updateAttendeeCount(UUID sessionId, Integer count) {
        LiveAuction session = liveAuctionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Live Session not found: " + sessionId));
        session.setAttendeeCount(count);
        session = liveAuctionRepository.save(session);
        return mapToLiveResponse(session);
    }

    @Override
    public LiveAuctionDTOs.LiveAuctionResponse getSessionByLotId(UUID lotId) {
        LiveAuction session = liveAuctionRepository.findByAuctionLotId(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("No live auction session found for lot: " + lotId));
        return mapToLiveResponse(session);
    }

    @Override
    public List<LiveAuctionDTOs.LiveAuctionResponse> getActiveSessions() {
        return liveAuctionRepository.findByStatus(LiveSessionStatus.LIVE).stream()
                .map(this::mapToLiveResponse)
                .collect(Collectors.toList());
    }

    private LiveAuctionDTOs.LiveAuctionResponse mapToLiveResponse(LiveAuction session) {
        return LiveAuctionDTOs.LiveAuctionResponse.builder()
                .sessionId(session.getSessionId())
                .auctioneerId(session.getAuctioneer().getId())
                .auctioneerName(session.getAuctioneer().getName())
                .auctionId(session.getAuction().getLotId())
                .auctionTitle(session.getAuction().getTitle())
                .currentLotIndex(session.getCurrentLotIndex())
                .status(session.getStatus())
                .attendeeCount(session.getAttendeeCount())
                .streamUrl(session.getStreamUrl())
                .startedAt(session.getStartedAt())
                .build();
    }
}
