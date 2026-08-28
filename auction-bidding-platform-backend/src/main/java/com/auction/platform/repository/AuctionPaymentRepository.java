package com.auction.platform.repository;

import com.auction.platform.model.AuctionPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuctionPaymentRepository extends JpaRepository<AuctionPayment, UUID> {
    Optional<AuctionPayment> findByLotLotId(UUID lotId);
    List<AuctionPayment> findByWinnerId(UUID winnerId);
}
