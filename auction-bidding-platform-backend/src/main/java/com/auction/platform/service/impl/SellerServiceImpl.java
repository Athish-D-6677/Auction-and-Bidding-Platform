package com.auction.platform.service.impl;

import com.auction.platform.dto.SellerDTOs;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.Seller;
import com.auction.platform.model.User;
import com.auction.platform.model.enums.KycStatus;
import com.auction.platform.repository.SellerRepository;
import com.auction.platform.repository.UserRepository;
import com.auction.platform.service.SellerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final UserRepository userRepository;

    public SellerServiceImpl(SellerRepository sellerRepository, UserRepository userRepository) {
        this.sellerRepository = sellerRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public SellerDTOs.SellerResponse registerSeller(UUID userId, SellerDTOs.SellerRegisterRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Seller seller = sellerRepository.findByUser(user).orElse(null);
        if (seller == null) {
            seller = Seller.builder()
                    .user(user)
                    .businessName(request.getBusinessName())
                    .pan(request.getPan())
                    .gstin(request.getGstin())
                    .bankAccountId(request.getBankAccountId())
                    .commissionTierId(request.getCommissionTierId() != null ? request.getCommissionTierId() : "STANDARD")
                    .kycStatus(KycStatus.APPROVED)
                    .totalLotsSold(0)
                    .build();
        } else {
            seller.setBusinessName(request.getBusinessName());
            seller.setPan(request.getPan());
            seller.setGstin(request.getGstin());
            seller.setBankAccountId(request.getBankAccountId());
        }

        seller = sellerRepository.save(seller);
        return mapToSellerResponse(seller);
    }

    @Override
    @Transactional
    public SellerDTOs.SellerResponse updateKycStatus(UUID sellerId, KycStatus status) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found: " + sellerId));
        seller.setKycStatus(status);
        seller = sellerRepository.save(seller);
        return mapToSellerResponse(seller);
    }

    @Override
    public SellerDTOs.SellerResponse getSellerById(UUID sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found: " + sellerId));
        return mapToSellerResponse(seller);
    }

    @Override
    public SellerDTOs.SellerResponse getSellerByUserId(UUID userId) {
        Seller seller = sellerRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Seller profile not found for user: " + userId));
        return mapToSellerResponse(seller);
    }

    @Override
    public List<SellerDTOs.SellerResponse> getAllSellers() {
        return sellerRepository.findAll().stream()
                .map(this::mapToSellerResponse)
                .collect(Collectors.toList());
    }

    private SellerDTOs.SellerResponse mapToSellerResponse(Seller seller) {
        return SellerDTOs.SellerResponse.builder()
                .sellerId(seller.getSellerId())
                .userId(seller.getUser().getId())
                .userEmail(seller.getUser().getEmail())
                .userName(seller.getUser().getName())
                .businessName(seller.getBusinessName())
                .pan(seller.getPan())
                .gstin(seller.getGstin())
                .kycStatus(seller.getKycStatus())
                .bankAccountId(seller.getBankAccountId())
                .commissionTierId(seller.getCommissionTierId())
                .totalLotsSold(seller.getTotalLotsSold())
                .build();
    }
}
