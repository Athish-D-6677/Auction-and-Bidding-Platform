package com.auction.platform.repository;

import com.auction.platform.model.LiveAuction;
import com.auction.platform.model.enums.LiveSessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LiveAuctionRepository extends JpaRepository<LiveAuction, UUID> {
    Optional<LiveAuction> findByAuctionLotId(UUID lotId);
    List<LiveAuction> findByStatus(LiveSessionStatus status);
}
