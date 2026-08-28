package com.auction.platform.repository;

import com.auction.platform.model.Dispute;
import com.auction.platform.model.enums.DisputeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DisputeRepository extends JpaRepository<Dispute, UUID> {
    List<Dispute> findByLotLotId(UUID lotId);
    List<Dispute> findByRaisedById(UUID raisedById);
    List<Dispute> findByStatus(DisputeStatus status);
}
