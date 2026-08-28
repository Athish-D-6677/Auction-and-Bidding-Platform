package com.auction.platform.service.impl;

import com.auction.platform.dto.DisputeDTOs;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.Dispute;
import com.auction.platform.model.Lot;
import com.auction.platform.model.User;
import com.auction.platform.model.enums.DisputeStatus;
import com.auction.platform.repository.DisputeRepository;
import com.auction.platform.repository.LotRepository;
import com.auction.platform.repository.UserRepository;
import com.auction.platform.service.DisputeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DisputeServiceImpl implements DisputeService {

    private final DisputeRepository disputeRepository;
    private final LotRepository lotRepository;
    private final UserRepository userRepository;

    public DisputeServiceImpl(DisputeRepository disputeRepository, LotRepository lotRepository, UserRepository userRepository) {
        this.disputeRepository = disputeRepository;
        this.lotRepository = lotRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public DisputeDTOs.DisputeResponse raiseDispute(UUID userId, DisputeDTOs.RaiseDisputeRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        Lot lot = lotRepository.findById(request.getLotId())
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + request.getLotId()));

        Dispute dispute = Dispute.builder()
                .lot(lot)
                .raisedBy(user)
                .type(request.getType())
                .description(request.getDescription())
                .evidenceUrls(request.getEvidenceUrls())
                .status(DisputeStatus.OPEN)
                .build();

        dispute = disputeRepository.save(dispute);
        return mapToDisputeResponse(dispute);
    }

    @Override
    @Transactional
    public DisputeDTOs.DisputeResponse sellerRespond(UUID disputeId, String responseText) {
        Dispute dispute = disputeRepository.findById(disputeId)
                .orElseThrow(() -> new ResourceNotFoundException("Dispute not found: " + disputeId));
        dispute.setStatus(DisputeStatus.SELLER_RESPONDED);
        dispute.setResolution("Seller Response: " + responseText);
        dispute = disputeRepository.save(dispute);
        return mapToDisputeResponse(dispute);
    }

    @Override
    @Transactional
    public DisputeDTOs.DisputeResponse adminResolve(UUID disputeId, DisputeDTOs.ResolveDisputeRequest request) {
        Dispute dispute = disputeRepository.findById(disputeId)
                .orElseThrow(() -> new ResourceNotFoundException("Dispute not found: " + disputeId));
        dispute.setStatus(DisputeStatus.RESOLVED);
        dispute.setResolution(request.getResolution());
        dispute.setResolvedAt(LocalDateTime.now());
        dispute = disputeRepository.save(dispute);
        return mapToDisputeResponse(dispute);
    }

    @Override
    public List<DisputeDTOs.DisputeResponse> getDisputesByStatus(DisputeStatus status) {
        List<Dispute> disputes = status != null ? disputeRepository.findByStatus(status) : disputeRepository.findAll();
        return disputes.stream().map(this::mapToDisputeResponse).collect(Collectors.toList());
    }

    @Override
    public List<DisputeDTOs.DisputeResponse> getUserDisputes(UUID userId) {
        return disputeRepository.findByRaisedById(userId).stream()
                .map(this::mapToDisputeResponse)
                .collect(Collectors.toList());
    }

    private DisputeDTOs.DisputeResponse mapToDisputeResponse(Dispute dispute) {
        return DisputeDTOs.DisputeResponse.builder()
                .disputeId(dispute.getDisputeId())
                .lotId(dispute.getLot().getLotId())
                .lotTitle(dispute.getLot().getTitle())
                .raisedById(dispute.getRaisedBy().getId())
                .raisedByName(dispute.getRaisedBy().getName())
                .type(dispute.getType())
                .description(dispute.getDescription())
                .evidenceUrls(dispute.getEvidenceUrls())
                .status(dispute.getStatus())
                .resolution(dispute.getResolution())
                .resolvedAt(dispute.getResolvedAt())
                .createdAt(dispute.getCreatedAt())
                .build();
    }
}
