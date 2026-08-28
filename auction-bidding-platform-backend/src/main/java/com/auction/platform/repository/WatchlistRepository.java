package com.auction.platform.repository;

import com.auction.platform.model.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, UUID> {
    List<Watchlist> findByBidderId(UUID bidderId);
    Optional<Watchlist> findByBidderIdAndLotLotId(UUID bidderId, UUID lotId);
    Boolean existsByBidderIdAndLotLotId(UUID bidderId, UUID lotId);
    void deleteByBidderIdAndLotLotId(UUID bidderId, UUID lotId);
}
