package com.auction.platform.controller;

import com.auction.platform.dto.LotDTOs;
import com.auction.platform.model.enums.AuctionType;
import com.auction.platform.model.enums.LotStatus;
import com.auction.platform.service.LotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lots")
@Tag(name = "Auction Lots", description = "Lot creation, updating, approval, listing, and closing APIs")
public class LotController {

    private final LotService lotService;

    public LotController(LotService lotService) {
        this.lotService = lotService;
    }

    @PostMapping
    @Operation(summary = "Create a new auction lot")
    public ResponseEntity<LotDTOs.LotResponse> createLot(
            @RequestParam UUID sellerUserId,
            @Valid @RequestBody LotDTOs.CreateLotRequest request) {
        LotDTOs.LotResponse response = lotService.createLot(sellerUserId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing lot")
    public ResponseEntity<LotDTOs.LotResponse> updateLot(
            @PathVariable UUID id,
            @Valid @RequestBody LotDTOs.CreateLotRequest request) {
        return ResponseEntity.ok(lotService.updateLot(id, request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get detailed information for a single lot")
    public ResponseEntity<LotDTOs.LotResponse> getLotById(@PathVariable UUID id) {
        return ResponseEntity.ok(lotService.getLotById(id));
    }

    @GetMapping
    @Operation(summary = "Get all lots or filter by category, type, and status")
    public ResponseEntity<List<LotDTOs.LotResponse>> filterLots(
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) AuctionType auctionType,
            @RequestParam(required = false) LotStatus status) {
        if (categoryId != null || auctionType != null || status != null) {
            return ResponseEntity.ok(lotService.filterLots(categoryId, auctionType, status));
        }
        return ResponseEntity.ok(lotService.getAllLots());
    }

    @PostMapping("/{id}/approve")
    @Operation(summary = "Approve lot for active public bidding (Admin)")
    public ResponseEntity<LotDTOs.LotResponse> approveLot(@PathVariable UUID id) {
        return ResponseEntity.ok(lotService.approveLot(id));
    }

    @PostMapping("/{id}/close")
    @Operation(summary = "Close auction lot and determine winner")
    public ResponseEntity<LotDTOs.LotResponse> closeAuction(@PathVariable UUID id) {
        return ResponseEntity.ok(lotService.closeAuction(id));
    }
}
