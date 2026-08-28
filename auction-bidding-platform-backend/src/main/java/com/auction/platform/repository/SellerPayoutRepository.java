package com.auction.platform.repository;

import com.auction.platform.model.SellerPayout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SellerPayoutRepository extends JpaRepository<SellerPayout, UUID> {
    Optional<SellerPayout> findByLotLotId(UUID lotId);
    List<SellerPayout> findBySellerSellerId(UUID sellerId);
}
