package com.auction.platform.controller;

import com.auction.platform.dto.BidDTOs;
import com.auction.platform.service.BidService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bids")
@Tag(name = "Bidding Engine", description = "Live bidding submission, history, and bidder bid history APIs")
public class BidController {

    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }

    @PostMapping
    @Operation(summary = "Place a live bid on a lot")
    public ResponseEntity<BidDTOs.BidResponse> placeBid(
            @RequestParam UUID bidderUserId,
            @Valid @RequestBody BidDTOs.PlaceBidRequest request) {
        BidDTOs.BidResponse response = bidService.placeBid(bidderUserId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/lot/{lotId}")
    @Operation(summary = "Get complete bid history for a lot")
    public ResponseEntity<List<BidDTOs.BidResponse>> getBidHistory(@PathVariable UUID lotId) {
        return ResponseEntity.ok(bidService.getBidHistory(lotId));
    }

    @GetMapping("/my-bids")
    @Operation(summary = "Get all active and past bids for current bidder")
    public ResponseEntity<List<BidDTOs.BidResponse>> getMyBids(@RequestParam UUID bidderUserId) {
        return ResponseEntity.ok(bidService.getBidderBids(bidderUserId));
    }
}
