package com.auction.platform.controller;

import com.auction.platform.dto.AnalyticsDTOs;
import com.auction.platform.service.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/analytics")
@Tag(name = "Platform Analytics", description = "System GMV, lot sell-through rate, category breakdown, and seller scorecards")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/platform")
    @Operation(summary = "Get overall platform analytics summary")
    public ResponseEntity<AnalyticsDTOs.PlatformAnalyticsResponse> getPlatformAnalytics() {
        return ResponseEntity.ok(analyticsService.getPlatformAnalytics());
    }

    @GetMapping("/lots")
    @Operation(summary = "Get lot performance summary")
    public ResponseEntity<AnalyticsDTOs.LotPerformanceSummary> getLotPerformanceSummary() {
        return ResponseEntity.ok(analyticsService.getLotPerformanceSummary());
    }

    @GetMapping("/seller/{sellerUserId}")
    @Operation(summary = "Get seller revenue and commission summary")
    public ResponseEntity<AnalyticsDTOs.SellerRevenueSummary> getSellerRevenueSummary(@PathVariable UUID sellerUserId) {
        return ResponseEntity.ok(analyticsService.getSellerRevenueSummary(sellerUserId));
    }
}
