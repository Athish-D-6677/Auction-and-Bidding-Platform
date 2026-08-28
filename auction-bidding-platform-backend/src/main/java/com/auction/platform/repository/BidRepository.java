package com.auction.platform.repository;

import com.auction.platform.model.Bid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BidRepository extends JpaRepository<Bid, UUID> {
    List<Bid> findByLotLotIdOrderByBidAtDesc(UUID lotId);
    List<Bid> findByBidderId(UUID bidderId);
    
    @Query("SELECT b FROM Bid b WHERE b.lot.lotId = :lotId ORDER BY b.amount DESC")
    List<Bid> findHighestBidsForLot(@Param("lotId") UUID lotId);

    Optional<Bid> findFirstByLotLotIdOrderByAmountDesc(UUID lotId);
}
