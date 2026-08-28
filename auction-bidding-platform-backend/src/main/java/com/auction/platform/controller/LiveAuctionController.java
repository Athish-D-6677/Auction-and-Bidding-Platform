package com.auction.platform.controller;

import com.auction.platform.dto.LiveAuctionDTOs;
import com.auction.platform.model.enums.LiveSessionStatus;
import com.auction.platform.service.LiveAuctionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/live")
@Tag(name = "Live Auction Room", description = "Live streaming session creation, auctioneer controls, and status sync APIs")
public class LiveAuctionController {

    private final LiveAuctionService liveAuctionService;

    public LiveAuctionController(LiveAuctionService liveAuctionService) {
        this.liveAuctionService = liveAuctionService;
    }

    @PostMapping("/sessions")
    @Operation(summary = "Create a live streaming auction session (Auctioneer)")
    public ResponseEntity<LiveAuctionDTOs.LiveAuctionResponse> createSession(
            @RequestParam UUID auctioneerUserId,
            @Valid @RequestBody LiveAuctionDTOs.CreateLiveSessionRequest request) {
        LiveAuctionDTOs.LiveAuctionResponse response = liveAuctionService.createSession(auctioneerUserId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/sessions/{id}/status")
    @Operation(summary = "Update live session status (LIVE, PAUSED, ENDED)")
    public ResponseEntity<LiveAuctionDTOs.LiveAuctionResponse> updateStatus(
            @PathVariable UUID id,
            @RequestParam LiveSessionStatus status) {
        return ResponseEntity.ok(liveAuctionService.updateStatus(id, status));
    }

    @PatchMapping("/sessions/{id}/lot")
    @Operation(summary = "Advance to next lot in auction sequence")
    public ResponseEntity<LiveAuctionDTOs.LiveAuctionResponse> advanceLot(
            @PathVariable UUID id,
            @RequestParam Integer nextLotIndex) {
        return ResponseEntity.ok(liveAuctionService.advanceLot(id, nextLotIndex));
    }

    @GetMapping("/active")
    @Operation(summary = "Get all currently active live streaming sessions")
    public ResponseEntity<List<LiveAuctionDTOs.LiveAuctionResponse>> getActiveSessions() {
        return ResponseEntity.ok(liveAuctionService.getActiveSessions());
    }

    @GetMapping("/lot/{lotId}")
    @Operation(summary = "Get live session details for a lot")
    public ResponseEntity<LiveAuctionDTOs.LiveAuctionResponse> getSessionByLotId(@PathVariable UUID lotId) {
        return ResponseEntity.ok(liveAuctionService.getSessionByLotId(lotId));
    }
}
