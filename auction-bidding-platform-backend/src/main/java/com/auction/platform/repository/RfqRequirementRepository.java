package com.auction.platform.repository;

import com.auction.platform.model.RfqRequirement;
import com.auction.platform.model.enums.RfqStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RfqRequirementRepository extends JpaRepository<RfqRequirement, UUID> {
    List<RfqRequirement> findByBuyerId(UUID buyerId);
    List<RfqRequirement> findByStatus(RfqStatus status);
}
