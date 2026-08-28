package com.auction.platform.controller;

import com.auction.platform.dto.EmdDTOs;
import com.auction.platform.service.EmdService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/emd")
@Tag(name = "EMD & Escrow Accounts", description = "Earnest Money Deposit (EMD) accounts, qualification checks, and refunds")
public class EmdController {

    private final EmdService emdService;

    public EmdController(EmdService emdService) {
        this.emdService = emdService;
    }

    @PostMapping("/deposit")
    @Operation(summary = "Initiate EMD deposit for bidding qualification")
    public ResponseEntity<EmdDTOs.EmdResponse> depositEmd(
            @RequestParam UUID bidderUserId,
            @Valid @RequestBody EmdDTOs.DepositEmdRequest request) {
        EmdDTOs.EmdResponse response = emdService.depositEmd(bidderUserId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/confirm")
    @Operation(summary = "Confirm receipt of EMD payment")
    public ResponseEntity<EmdDTOs.EmdResponse> confirmEmd(@PathVariable UUID id) {
        return ResponseEntity.ok(emdService.confirmEmd(id));
    }

    @PostMapping("/{id}/refund")
    @Operation(summary = "Refund EMD to unsuccessful bidder bank account")
    public ResponseEntity<EmdDTOs.EmdResponse> refundEmd(@PathVariable UUID id) {
        return ResponseEntity.ok(emdService.refundEmd(id));
    }

    @GetMapping("/qualification")
    @Operation(summary = "Check if bidder is qualified to place bids on a lot")
    public ResponseEntity<Boolean> checkQualification(
            @RequestParam UUID bidderUserId,
            @RequestParam(required = false) UUID lotId) {
        return ResponseEntity.ok(emdService.checkQualification(bidderUserId, lotId));
    }

    @GetMapping("/my-emds")
    @Operation(summary = "Get EMD ledger accounts for current bidder")
    public ResponseEntity<List<EmdDTOs.EmdResponse>> getMyEmds(@RequestParam UUID bidderUserId) {
        return ResponseEntity.ok(emdService.getBidderEmds(bidderUserId));
    }
}
