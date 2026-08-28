package com.auction.platform.controller;

import com.auction.platform.dto.ProxyBidDTOs;
import com.auction.platform.service.ProxyBidService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bids/proxy")
@Tag(name = "Proxy Bidding", description = "Set maximum automated proxy bids and manage proxy limits")
public class ProxyBidController {

    private final ProxyBidService proxyBidService;

    public ProxyBidController(ProxyBidService proxyBidService) {
        this.proxyBidService = proxyBidService;
    }

    @PostMapping
    @Operation(summary = "Set or update proxy maximum bid amount")
    public ResponseEntity<ProxyBidDTOs.ProxyBidResponse> setProxyBid(
            @RequestParam UUID bidderUserId,
            @Valid @RequestBody ProxyBidDTOs.CreateProxyBidRequest request) {
        ProxyBidDTOs.ProxyBidResponse response = proxyBidService.setProxyBid(bidderUserId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancel an active proxy bid")
    public ResponseEntity<ProxyBidDTOs.ProxyBidResponse> cancelProxyBid(
            @RequestParam UUID bidderUserId,
            @PathVariable UUID id) {
        return ResponseEntity.ok(proxyBidService.cancelProxyBid(bidderUserId, id));
    }

    @GetMapping("/my-proxies")
    @Operation(summary = "List all proxy bids configured by current bidder")
    public ResponseEntity<List<ProxyBidDTOs.ProxyBidResponse>> getMyProxyBids(@RequestParam UUID bidderUserId) {
        return ResponseEntity.ok(proxyBidService.getBidderProxyBids(bidderUserId));
    }
}
