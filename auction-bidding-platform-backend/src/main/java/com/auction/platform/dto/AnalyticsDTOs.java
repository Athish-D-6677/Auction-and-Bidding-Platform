package com.auction.platform.dto;

import java.math.BigDecimal;
import java.util.Map;

public class AnalyticsDTOs {

    public static class PlatformAnalyticsResponse {
        private Double lotSoldPercentage;
        private BigDecimal totalGmv;
        private BigDecimal commissionRevenue;
        private Long activeBiddersCount;
        private Double disputeRate;
        private Map<String, BigDecimal> gmvByCategory;
        private Map<String, Long> lotOutcomeSplit;

        public PlatformAnalyticsResponse() {}

        public PlatformAnalyticsResponse(Double lotSoldPercentage, BigDecimal totalGmv, BigDecimal commissionRevenue, Long activeBiddersCount, Double disputeRate, Map<String, BigDecimal> gmvByCategory, Map<String, Long> lotOutcomeSplit) {
            this.lotSoldPercentage = lotSoldPercentage;
            this.totalGmv = totalGmv;
            this.commissionRevenue = commissionRevenue;
            this.activeBiddersCount = activeBiddersCount;
            this.disputeRate = disputeRate;
            this.gmvByCategory = gmvByCategory;
            this.lotOutcomeSplit = lotOutcomeSplit;
        }

        public Double getLotSoldPercentage() { return lotSoldPercentage; }
        public void setLotSoldPercentage(Double lotSoldPercentage) { this.lotSoldPercentage = lotSoldPercentage; }

        public BigDecimal getTotalGmv() { return totalGmv; }
        public void setTotalGmv(BigDecimal totalGmv) { this.totalGmv = totalGmv; }

        public BigDecimal getCommissionRevenue() { return commissionRevenue; }
        public void setCommissionRevenue(BigDecimal commissionRevenue) { this.commissionRevenue = commissionRevenue; }

        public Long getActiveBiddersCount() { return activeBiddersCount; }
        public void setActiveBiddersCount(Long activeBiddersCount) { this.activeBiddersCount = activeBiddersCount; }

        public Double getDisputeRate() { return disputeRate; }
        public void setDisputeRate(Double disputeRate) { this.disputeRate = disputeRate; }

        public Map<String, BigDecimal> getGmvByCategory() { return gmvByCategory; }
        public void setGmvByCategory(Map<String, BigDecimal> gmvByCategory) { this.gmvByCategory = gmvByCategory; }

        public Map<String, Long> getLotOutcomeSplit() { return lotOutcomeSplit; }
        public void setLotOutcomeSplit(Map<String, Long> lotOutcomeSplit) { this.lotOutcomeSplit = lotOutcomeSplit; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private Double lotSoldPercentage;
            private BigDecimal totalGmv;
            private BigDecimal commissionRevenue;
            private Long activeBiddersCount;
            private Double disputeRate;
            private Map<String, BigDecimal> gmvByCategory;
            private Map<String, Long> lotOutcomeSplit;

            public Builder lotSoldPercentage(Double lotSoldPercentage) { this.lotSoldPercentage = lotSoldPercentage; return this; }
            public Builder totalGmv(BigDecimal totalGmv) { this.totalGmv = totalGmv; return this; }
            public Builder commissionRevenue(BigDecimal commissionRevenue) { this.commissionRevenue = commissionRevenue; return this; }
            public Builder activeBiddersCount(Long activeBiddersCount) { this.activeBiddersCount = activeBiddersCount; return this; }
            public Builder disputeRate(Double disputeRate) { this.disputeRate = disputeRate; return this; }
            public Builder gmvByCategory(Map<String, BigDecimal> gmvByCategory) { this.gmvByCategory = gmvByCategory; return this; }
            public Builder lotOutcomeSplit(Map<String, Long> lotOutcomeSplit) { this.lotOutcomeSplit = lotOutcomeSplit; return this; }

            public PlatformAnalyticsResponse build() {
                return new PlatformAnalyticsResponse(lotSoldPercentage, totalGmv, commissionRevenue, activeBiddersCount, disputeRate, gmvByCategory, lotOutcomeSplit);
            }
        }
    }

    public static class LotPerformanceSummary {
        private Long totalLots;
        private Long activeLots;
        private Long soldLots;
        private Long unsoldLots;
        private BigDecimal averageHammerPrice;

        public LotPerformanceSummary() {}

        public LotPerformanceSummary(Long totalLots, Long activeLots, Long soldLots, Long unsoldLots, BigDecimal averageHammerPrice) {
            this.totalLots = totalLots;
            this.activeLots = activeLots;
            this.soldLots = soldLots;
            this.unsoldLots = unsoldLots;
            this.averageHammerPrice = averageHammerPrice;
        }

        public Long getTotalLots() { return totalLots; }
        public void setTotalLots(Long totalLots) { this.totalLots = totalLots; }

        public Long getActiveLots() { return activeLots; }
        public void setActiveLots(Long activeLots) { this.activeLots = activeLots; }

        public Long getSoldLots() { return soldLots; }
        public void setSoldLots(Long soldLots) { this.soldLots = soldLots; }

        public Long getUnsoldLots() { return unsoldLots; }
        public void setUnsoldLots(Long unsoldLots) { this.unsoldLots = unsoldLots; }

        public BigDecimal getAverageHammerPrice() { return averageHammerPrice; }
        public void setAverageHammerPrice(BigDecimal averageHammerPrice) { this.averageHammerPrice = averageHammerPrice; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private Long totalLots;
            private Long activeLots;
            private Long soldLots;
            private Long unsoldLots;
            private BigDecimal averageHammerPrice;

            public Builder totalLots(Long totalLots) { this.totalLots = totalLots; return this; }
            public Builder activeLots(Long activeLots) { this.activeLots = activeLots; return this; }
            public Builder soldLots(Long soldLots) { this.soldLots = soldLots; return this; }
            public Builder unsoldLots(Long unsoldLots) { this.unsoldLots = unsoldLots; return this; }
            public Builder averageHammerPrice(BigDecimal averageHammerPrice) { this.averageHammerPrice = averageHammerPrice; return this; }

            public LotPerformanceSummary build() {
                return new LotPerformanceSummary(totalLots, activeLots, soldLots, unsoldLots, averageHammerPrice);
            }
        }
    }

    public static class SellerRevenueSummary {
        private Long sellerTotalLots;
        private BigDecimal grossSales;
        private BigDecimal totalCommissionPaid;
        private BigDecimal netPayoutReceived;

        public SellerRevenueSummary() {}

        public SellerRevenueSummary(Long sellerTotalLots, BigDecimal grossSales, BigDecimal totalCommissionPaid, BigDecimal netPayoutReceived) {
            this.sellerTotalLots = sellerTotalLots;
            this.grossSales = grossSales;
            this.totalCommissionPaid = totalCommissionPaid;
            this.netPayoutReceived = netPayoutReceived;
        }

        public Long getSellerTotalLots() { return sellerTotalLots; }
        public void setSellerTotalLots(Long sellerTotalLots) { this.sellerTotalLots = sellerTotalLots; }

        public BigDecimal getGrossSales() { return grossSales; }
        public void setGrossSales(BigDecimal grossSales) { this.grossSales = grossSales; }

        public BigDecimal getTotalCommissionPaid() { return totalCommissionPaid; }
        public void setTotalCommissionPaid(BigDecimal totalCommissionPaid) { this.totalCommissionPaid = totalCommissionPaid; }

        public BigDecimal getNetPayoutReceived() { return netPayoutReceived; }
        public void setNetPayoutReceived(BigDecimal netPayoutReceived) { this.netPayoutReceived = netPayoutReceived; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private Long sellerTotalLots;
            private BigDecimal grossSales;
            private BigDecimal totalCommissionPaid;
            private BigDecimal netPayoutReceived;

            public Builder sellerTotalLots(Long sellerTotalLots) { this.sellerTotalLots = sellerTotalLots; return this; }
            public Builder grossSales(BigDecimal grossSales) { this.grossSales = grossSales; return this; }
            public Builder totalCommissionPaid(BigDecimal totalCommissionPaid) { this.totalCommissionPaid = totalCommissionPaid; return this; }
            public Builder netPayoutReceived(BigDecimal netPayoutReceived) { this.netPayoutReceived = netPayoutReceived; return this; }

            public SellerRevenueSummary build() {
                return new SellerRevenueSummary(sellerTotalLots, grossSales, totalCommissionPaid, netPayoutReceived);
            }
        }
    }
}
