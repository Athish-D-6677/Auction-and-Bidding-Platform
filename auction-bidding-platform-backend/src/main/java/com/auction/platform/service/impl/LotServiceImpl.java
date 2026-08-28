package com.auction.platform.service.impl;

import com.auction.platform.dto.LotDTOs;
import com.auction.platform.exception.ReservePriceBelowStartingBidException;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.Bid;
import com.auction.platform.model.Lot;
import com.auction.platform.model.Seller;
import com.auction.platform.model.enums.AuctionType;
import com.auction.platform.model.enums.BidStatus;
import com.auction.platform.model.enums.LotStatus;
import com.auction.platform.repository.BidRepository;
import com.auction.platform.repository.LotRepository;
import com.auction.platform.repository.SellerRepository;
import com.auction.platform.service.LotService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class LotServiceImpl implements LotService {

    private final LotRepository lotRepository;
    private final SellerRepository sellerRepository;
    private final BidRepository bidRepository;

    public LotServiceImpl(LotRepository lotRepository, SellerRepository sellerRepository, BidRepository bidRepository) {
        this.lotRepository = lotRepository;
        this.sellerRepository = sellerRepository;
        this.bidRepository = bidRepository;
    }

    @Override
    @Transactional
    public LotDTOs.LotResponse createLot(UUID sellerUserId, LotDTOs.CreateLotRequest request) {
        Seller seller = sellerRepository.findByUserId(sellerUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Seller account not found for user: " + sellerUserId));

        if (request.getReservePrice() != null && request.getReservePrice().compareTo(request.getStartingBid()) < 0) {
            throw new ReservePriceBelowStartingBidException("Reserve price cannot be less than starting bid");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startAt = request.getStartAt() != null ? request.getStartAt() : now;
        LocalDateTime endAt = request.getEndAt() != null ? request.getEndAt() : now.plusDays(7);

        Lot lot = Lot.builder()
                .seller(seller)
                .title(request.getTitle())
                .description(request.getDescription())
                .categoryId(request.getCategoryId() != null ? request.getCategoryId() : "GENERAL")
                .itemCondition(request.getItemCondition())
                .auctionType(request.getAuctionType())
                .startingBid(request.getStartingBid())
                .reservePrice(request.getReservePrice())
                .emdRequired(request.getEmdRequired() != null ? request.getEmdRequired() : BigDecimal.valueOf(500))
                .status(LotStatus.ACTIVE)
                .startAt(startAt)
                .endAt(endAt)
                .currentHighestBid(request.getStartingBid())
                .extensionCount(0)
                .build();

        lot = lotRepository.save(lot);
        return mapToLotResponse(lot);
    }

    @Override
    @Transactional
    public LotDTOs.LotResponse updateLot(UUID lotId, LotDTOs.CreateLotRequest request) {
        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));

        if (request.getReservePrice() != null && request.getReservePrice().compareTo(request.getStartingBid()) < 0) {
            throw new ReservePriceBelowStartingBidException("Reserve price cannot be less than starting bid");
        }

        lot.setTitle(request.getTitle());
        lot.setDescription(request.getDescription());
        lot.setCategoryId(request.getCategoryId());
        lot.setItemCondition(request.getItemCondition());
        lot.setAuctionType(request.getAuctionType());
        lot.setStartingBid(request.getStartingBid());
        lot.setReservePrice(request.getReservePrice());
        if (request.getEmdRequired() != null) lot.setEmdRequired(request.getEmdRequired());
        if (request.getStartAt() != null) lot.setStartAt(request.getStartAt());
        if (request.getEndAt() != null) lot.setEndAt(request.getEndAt());

        lot = lotRepository.save(lot);
        return mapToLotResponse(lot);
    }

    @Override
    public LotDTOs.LotResponse getLotById(UUID lotId) {
        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));
        return mapToLotResponse(lot);
    }

    @Override
    public List<LotDTOs.LotResponse> getAllLots() {
        return lotRepository.findAll().stream()
                .map(this::mapToLotResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LotDTOs.LotResponse> filterLots(String categoryId, AuctionType auctionType, LotStatus status) {
        return lotRepository.filterLots(categoryId, auctionType, status).stream()
                .map(this::mapToLotResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public LotDTOs.LotResponse approveLot(UUID lotId) {
        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));
        lot.setStatus(LotStatus.ACTIVE);
        lot = lotRepository.save(lot);
        return mapToLotResponse(lot);
    }

    @Override
    @Transactional
    public LotDTOs.LotResponse closeAuction(UUID lotId) {
        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));

        Optional<Bid> topBidOpt = bidRepository.findFirstByLotLotIdOrderByAmountDesc(lotId);
        if (topBidOpt.isPresent()) {
            Bid topBid = topBidOpt.get();
            if (lot.getReservePrice() == null || topBid.getAmount().compareTo(lot.getReservePrice()) >= 0) {
                lot.setStatus(LotStatus.CLOSED);
                lot.setWinner(topBid.getBidder());
                topBid.setStatus(BidStatus.WINNING);
                bidRepository.save(topBid);

                Seller seller = lot.getSeller();
                seller.setTotalLotsSold(seller.getTotalLotsSold() + 1);
                sellerRepository.save(seller);
            } else {
                lot.setStatus(LotStatus.UNSOLD);
            }
        } else {
            lot.setStatus(LotStatus.UNSOLD);
        }

        lot = lotRepository.save(lot);
        return mapToLotResponse(lot);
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
