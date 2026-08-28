package com.auction.platform.repository;

import com.auction.platform.model.EmdAccount;
import com.auction.platform.model.enums.EmdStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmdAccountRepository extends JpaRepository<EmdAccount, UUID> {
    List<EmdAccount> findByBidderId(UUID bidderId);
    Optional<EmdAccount> findByBidderIdAndLotLotId(UUID bidderId, UUID lotId);
    List<EmdAccount> findByBidderIdAndStatus(UUID bidderId, EmdStatus status);
}
