package com.auction.platform.service.impl;

import com.auction.platform.dto.LotDTOs;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.Lot;
import com.auction.platform.model.User;
import com.auction.platform.model.Watchlist;
import com.auction.platform.repository.LotRepository;
import com.auction.platform.repository.UserRepository;
import com.auction.platform.repository.WatchlistRepository;
import com.auction.platform.service.WatchlistService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class WatchlistServiceImpl implements WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final LotRepository lotRepository;

    public WatchlistServiceImpl(WatchlistRepository watchlistRepository, UserRepository userRepository, LotRepository lotRepository) {
        this.watchlistRepository = watchlistRepository;
        this.userRepository = userRepository;
        this.lotRepository = lotRepository;
    }

    @Override
    @Transactional
    public void addToWatchlist(UUID bidderUserId, UUID lotId) {
        if (!watchlistRepository.existsByBidderIdAndLotLotId(bidderUserId, lotId)) {
            User bidder = userRepository.findById(bidderUserId)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found: " + bidderUserId));
            Lot lot = lotRepository.findById(lotId)
                    .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));

            Watchlist watchlist = Watchlist.builder()
                    .bidder(bidder)
                    .lot(lot)
                    .build();
            watchlistRepository.save(watchlist);
        }
    }

    @Override
    @Transactional
    public void removeFromWatchlist(UUID bidderUserId, UUID lotId) {
        watchlistRepository.deleteByBidderIdAndLotLotId(bidderUserId, lotId);
    }

    @Override
    public List<LotDTOs.LotResponse> getBidderWatchlist(UUID bidderUserId) {
        List<Watchlist> list = watchlistRepository.findByBidderId(bidderUserId);
        return list.stream()
                .map(w -> mapToLotResponse(w.getLot()))
                .collect(Collectors.toList());
    }

    @Override
    public Boolean isWatchlisted(UUID bidderUserId, UUID lotId) {
        return watchlistRepository.existsByBidderIdAndLotLotId(bidderUserId, lotId);
    }

    private LotDTOs.LotResponse mapToLotResponse(Lot lot) {
        return LotDTOs.LotResponse.builder()
                .lotId(lot.getLotId())
                .sellerId(lot.getSeller().getSellerId())
                .sellerBusinessName(lot.getSeller().getBusinessName())
                .title(lot.getTitle())
                .description(lot.getDescription())
                .categoryId(lot.getCategoryId())
                .itemCondition(lot.getItemCondition())
                .auctionType(lot.getAuctionType())
                .startingBid(lot.getStartingBid())
                .reservePrice(lot.getReservePrice())
                .emdRequired(lot.getEmdRequired())
                .status(lot.getStatus())
                .startAt(lot.getStartAt())
                .endAt(lot.getEndAt())
                .currentHighestBid(lot.getCurrentHighestBid())
                .winnerId(lot.getWinner() != null ? lot.getWinner().getId() : null)
                .winnerName(lot.getWinner() != null ? lot.getWinner().getName() : null)
                .extensionCount(lot.getExtensionCount())
                .build();
    }
}
