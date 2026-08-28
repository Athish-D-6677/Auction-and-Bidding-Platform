package com.auction.platform.repository;

import com.auction.platform.model.ProxyBid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProxyBidRepository extends JpaRepository<ProxyBid, UUID> {
    Optional<ProxyBid> findByLotLotIdAndBidderId(UUID lotId, UUID bidderId);
    List<ProxyBid> findByLotLotIdAndIsActiveTrueOrderByMaxAmountDesc(UUID lotId);
    List<ProxyBid> findByBidderId(UUID bidderId);
}
