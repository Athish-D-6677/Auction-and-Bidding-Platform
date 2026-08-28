package com.auction.platform.service;

import com.auction.platform.dto.AnalyticsDTOs;

import java.util.UUID;

public interface AnalyticsService {
    AnalyticsDTOs.PlatformAnalyticsResponse getPlatformAnalytics();
    AnalyticsDTOs.LotPerformanceSummary getLotPerformanceSummary();
    AnalyticsDTOs.SellerRevenueSummary getSellerRevenueSummary(UUID sellerUserId);
}
