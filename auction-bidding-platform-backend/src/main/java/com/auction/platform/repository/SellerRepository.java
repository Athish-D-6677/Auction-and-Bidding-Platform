package com.auction.platform.repository;

import com.auction.platform.model.Seller;
import com.auction.platform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SellerRepository extends JpaRepository<Seller, UUID> {
    Optional<Seller> findByUser(User user);
    Optional<Seller> findByUserId(UUID userId);
}
