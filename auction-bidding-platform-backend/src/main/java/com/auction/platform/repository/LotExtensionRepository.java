package com.auction.platform.repository;

import com.auction.platform.model.LotExtension;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface LotExtensionRepository extends JpaRepository<LotExtension, UUID> {
    List<LotExtension> findByLotLotIdOrderByExtensionNumberAsc(UUID lotId);
    Integer countByLotLotId(UUID lotId);
}
