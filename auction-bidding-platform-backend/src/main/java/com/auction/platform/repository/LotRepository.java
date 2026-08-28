package com.auction.platform.repository;

import com.auction.platform.model.Lot;
import com.auction.platform.model.enums.AuctionType;
import com.auction.platform.model.enums.LotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface LotRepository extends JpaRepository<Lot, UUID> {
    List<Lot> findByStatus(LotStatus status);
    List<Lot> findBySellerSellerId(UUID sellerId);
    List<Lot> findByCategoryId(String categoryId);

    @Query("SELECT l FROM Lot l WHERE " +
           "(:categoryId IS NULL OR l.categoryId = :categoryId) AND " +
           "(:auctionType IS NULL OR l.auctionType = :auctionType) AND " +
           "(:status IS NULL OR l.status = :status)")
    List<Lot> filterLots(@Param("categoryId") String categoryId,
                         @Param("auctionType") AuctionType auctionType,
                         @Param("status") LotStatus status);

    List<Lot> findByStatusInAndEndAtBefore(List<LotStatus> statuses, LocalDateTime now);
}
