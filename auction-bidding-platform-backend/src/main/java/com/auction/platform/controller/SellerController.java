package com.auction.platform.controller;

import com.auction.platform.dto.SellerDTOs;
import com.auction.platform.model.enums.KycStatus;
import com.auction.platform.service.SellerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sellers")
@Tag(name = "Sellers & KYC", description = "Seller registration, profile, and KYC management APIs")
public class SellerController {

    private final SellerService sellerService;

    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register or update seller profile")
    public ResponseEntity<SellerDTOs.SellerResponse> registerSeller(
            @RequestParam UUID userId,
            @Valid @RequestBody SellerDTOs.SellerRegisterRequest request) {
        SellerDTOs.SellerResponse response = sellerService.registerSeller(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get seller details by ID")
    public ResponseEntity<SellerDTOs.SellerResponse> getSellerById(@PathVariable UUID id) {
        return ResponseEntity.ok(sellerService.getSellerById(id));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get seller profile by user ID")
    public ResponseEntity<SellerDTOs.SellerResponse> getSellerByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(sellerService.getSellerByUserId(userId));
    }

    @GetMapping
    @Operation(summary = "List all registered sellers")
    public ResponseEntity<List<SellerDTOs.SellerResponse>> getAllSellers() {
        return ResponseEntity.ok(sellerService.getAllSellers());
    }

    @PatchMapping("/{id}/kyc")
    @Operation(summary = "Update seller KYC approval status (Admin)")
    public ResponseEntity<SellerDTOs.SellerResponse> updateKycStatus(
            @PathVariable UUID id,
            @RequestParam KycStatus status) {
        return ResponseEntity.ok(sellerService.updateKycStatus(id, status));
    }
}
