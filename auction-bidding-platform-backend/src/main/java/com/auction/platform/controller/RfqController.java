package com.auction.platform.controller;

import com.auction.platform.dto.RfqDTOs;
import com.auction.platform.service.RfqService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/rfq")
@Tag(name = "Procurement & RFQ (Reverse Auction)", description = "Request for Proposal and reverse auction procurement APIs")
public class RfqController {

    private final RfqService rfqService;

    public RfqController(RfqService rfqService) {
        this.rfqService = rfqService;
    }

    @PostMapping
    @Operation(summary = "Create a new procurement RFQ requirement")
    public ResponseEntity<RfqDTOs.RfqResponse> createRfq(
            @RequestParam UUID buyerUserId,
            @Valid @RequestBody RfqDTOs.CreateRfqRequest request) {
        RfqDTOs.RfqResponse response = rfqService.createRfq(buyerUserId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/open")
    @Operation(summary = "Get all open RFQs for supplier bidding")
    public ResponseEntity<List<RfqDTOs.RfqResponse>> getOpenRfqs() {
        return ResponseEntity.ok(rfqService.getOpenRfqs());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get single RFQ details by ID")
    public ResponseEntity<RfqDTOs.RfqResponse> getRfqById(@PathVariable UUID id) {
        return ResponseEntity.ok(rfqService.getRfqById(id));
    }

    @PostMapping("/{id}/close")
    @Operation(summary = "Close RFQ and award to lowest bidder")
    public ResponseEntity<RfqDTOs.RfqResponse> closeRfq(@PathVariable UUID id) {
        return ResponseEntity.ok(rfqService.closeRfq(id));
    }
}
