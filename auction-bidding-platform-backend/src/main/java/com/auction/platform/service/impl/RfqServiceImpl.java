package com.auction.platform.service.impl;

import com.auction.platform.dto.RfqDTOs;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.RfqRequirement;
import com.auction.platform.model.User;
import com.auction.platform.model.enums.RfqStatus;
import com.auction.platform.repository.RfqRequirementRepository;
import com.auction.platform.repository.UserRepository;
import com.auction.platform.service.RfqService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RfqServiceImpl implements RfqService {

    private final RfqRequirementRepository rfqRepository;
    private final UserRepository userRepository;

    public RfqServiceImpl(RfqRequirementRepository rfqRepository, UserRepository userRepository) {
        this.rfqRepository = rfqRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public RfqDTOs.RfqResponse createRfq(UUID buyerUserId, RfqDTOs.CreateRfqRequest request) {
        User buyer = userRepository.findById(buyerUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + buyerUserId));

        RfqRequirement rfq = RfqRequirement.builder()
                .buyer(buyer)
                .title(request.getTitle())
                .description(request.getDescription())
                .quantity(request.getQuantity())
                .unit(request.getUnit())
                .deliveryBy(request.getDeliveryBy())
                .budgetCeiling(request.getBudgetCeiling())
                .status(RfqStatus.OPEN)
                .isOpen(true)
                .build();

        rfq = rfqRepository.save(rfq);
        return mapToRfqResponse(rfq);
    }

    @Override
    public List<RfqDTOs.RfqResponse> getOpenRfqs() {
        return rfqRepository.findByStatus(RfqStatus.OPEN).stream()
                .map(this::mapToRfqResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RfqDTOs.RfqResponse getRfqById(UUID rfqId) {
        RfqRequirement rfq = rfqRepository.findById(rfqId)
                .orElseThrow(() -> new ResourceNotFoundException("RFQ not found: " + rfqId));
        return mapToRfqResponse(rfq);
    }

    @Override
    @Transactional
    public RfqDTOs.RfqResponse closeRfq(UUID rfqId) {
        RfqRequirement rfq = rfqRepository.findById(rfqId)
                .orElseThrow(() -> new ResourceNotFoundException("RFQ not found: " + rfqId));
        rfq.setStatus(RfqStatus.CLOSED);
        rfq.setIsOpen(false);
        rfq = rfqRepository.save(rfq);
        return mapToRfqResponse(rfq);
    }

    private RfqDTOs.RfqResponse mapToRfqResponse(RfqRequirement rfq) {
        return RfqDTOs.RfqResponse.builder()
                .rfqId(rfq.getRfqId())
                .buyerId(rfq.getBuyer().getId())
                .buyerName(rfq.getBuyer().getName())
                .title(rfq.getTitle())
                .description(rfq.getDescription())
                .quantity(rfq.getQuantity())
                .unit(rfq.getUnit())
                .deliveryBy(rfq.getDeliveryBy())
                .budgetCeiling(rfq.getBudgetCeiling())
                .status(rfq.getStatus())
                .isOpen(rfq.getIsOpen())
                .createdAt(rfq.getCreatedAt())
                .build();
    }
}
