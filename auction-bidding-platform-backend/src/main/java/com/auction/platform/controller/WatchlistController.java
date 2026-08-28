package com.auction.platform.controller;

import com.auction.platform.dto.LotDTOs;
import com.auction.platform.service.WatchlistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/watchlist")
@Tag(name = "Bidder Watchlist", description = "Add, remove, and list watchlisted lots for bidders")
public class WatchlistController {

    private final WatchlistService watchlistService;

    public WatchlistController(WatchlistService watchlistService) {
        this.watchlistService = watchlistService;
    }

    @PostMapping("/{lotId}")
    @Operation(summary = "Add lot to bidder watchlist")
    public ResponseEntity<Void> addToWatchlist(
            @RequestParam UUID bidderUserId,
            @PathVariable UUID lotId) {
        watchlistService.addToWatchlist(bidderUserId, lotId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{lotId}")
    @Operation(summary = "Remove lot from bidder watchlist")
    public ResponseEntity<Void> removeFromWatchlist(
            @RequestParam UUID bidderUserId,
            @PathVariable UUID lotId) {
        watchlistService.removeFromWatchlist(bidderUserId, lotId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @Operation(summary = "Get watchlisted lots for current bidder")
    public ResponseEntity<List<LotDTOs.LotResponse>> getWatchlist(@RequestParam UUID bidderUserId) {
        return ResponseEntity.ok(watchlistService.getBidderWatchlist(bidderUserId));
    }

    @GetMapping("/{lotId}/status")
    @Operation(summary = "Check if a lot is in bidder watchlist")
    public ResponseEntity<Boolean> isWatchlisted(
            @RequestParam UUID bidderUserId,
            @PathVariable UUID lotId) {
        return ResponseEntity.ok(watchlistService.isWatchlisted(bidderUserId, lotId));
    }
}
