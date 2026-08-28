package com.auction.platform.dto;

import com.auction.platform.model.enums.KycStatus;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class SellerDTOs {

    public static class SellerRegisterRequest {
        @NotBlank(message = "Business name is required")
        private String businessName;

        @NotBlank(message = "PAN is required")
        private String pan;

        private String gstin;
        private String bankAccountId;
        private String commissionTierId;

        public SellerRegisterRequest() {}

        public SellerRegisterRequest(String businessName, String pan, String gstin, String bankAccountId, String commissionTierId) {
            this.businessName = businessName;
            this.pan = pan;
            this.gstin = gstin;
            this.bankAccountId = bankAccountId;
            this.commissionTierId = commissionTierId;
        }

        public String getBusinessName() { return businessName; }
        public void setBusinessName(String businessName) { this.businessName = businessName; }

        public String getPan() { return pan; }
        public void setPan(String pan) { this.pan = pan; }

        public String getGstin() { return gstin; }
        public void setGstin(String gstin) { this.gstin = gstin; }

        public String getBankAccountId() { return bankAccountId; }
        public void setBankAccountId(String bankAccountId) { this.bankAccountId = bankAccountId; }

        public String getCommissionTierId() { return commissionTierId; }
        public void setCommissionTierId(String commissionTierId) { this.commissionTierId = commissionTierId; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String businessName;
            private String pan;
            private String gstin;
            private String bankAccountId;
            private String commissionTierId;

            public Builder businessName(String businessName) { this.businessName = businessName; return this; }
            public Builder pan(String pan) { this.pan = pan; return this; }
            public Builder gstin(String gstin) { this.gstin = gstin; return this; }
            public Builder bankAccountId(String bankAccountId) { this.bankAccountId = bankAccountId; return this; }
            public Builder commissionTierId(String commissionTierId) { this.commissionTierId = commissionTierId; return this; }

            public SellerRegisterRequest build() {
                return new SellerRegisterRequest(businessName, pan, gstin, bankAccountId, commissionTierId);
            }
        }
    }

    public static class SellerResponse {
        private UUID sellerId;
        private UUID userId;
        private String userEmail;
        private String userName;
        private String businessName;
        private String pan;
        private String gstin;
        private KycStatus kycStatus;
        private String bankAccountId;
        private String commissionTierId;
        private Integer totalLotsSold;

        public SellerResponse() {}

        public SellerResponse(UUID sellerId, UUID userId, String userEmail, String userName, String businessName, String pan, String gstin, KycStatus kycStatus, String bankAccountId, String commissionTierId, Integer totalLotsSold) {
            this.sellerId = sellerId;
            this.userId = userId;
            this.userEmail = userEmail;
            this.userName = userName;
            this.businessName = businessName;
            this.pan = pan;
            this.gstin = gstin;
            this.kycStatus = kycStatus;
            this.bankAccountId = bankAccountId;
            this.commissionTierId = commissionTierId;
            this.totalLotsSold = totalLotsSold;
        }

        public UUID getSellerId() { return sellerId; }
        public void setSellerId(UUID sellerId) { this.sellerId = sellerId; }

        public UUID getUserId() { return userId; }
        public void setUserId(UUID userId) { this.userId = userId; }

        public String getUserEmail() { return userEmail; }
        public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }

        public String getBusinessName() { return businessName; }
        public void setBusinessName(String businessName) { this.businessName = businessName; }

        public String getPan() { return pan; }
        public void setPan(String pan) { this.pan = pan; }

        public String getGstin() { return gstin; }
        public void setGstin(String gstin) { this.gstin = gstin; }

        public KycStatus getKycStatus() { return kycStatus; }
        public void setKycStatus(KycStatus kycStatus) { this.kycStatus = kycStatus; }

        public String getBankAccountId() { return bankAccountId; }
        public void setBankAccountId(String bankAccountId) { this.bankAccountId = bankAccountId; }

        public String getCommissionTierId() { return commissionTierId; }
        public void setCommissionTierId(String commissionTierId) { this.commissionTierId = commissionTierId; }

        public Integer getTotalLotsSold() { return totalLotsSold; }
        public void setTotalLotsSold(Integer totalLotsSold) { this.totalLotsSold = totalLotsSold; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID sellerId;
            private UUID userId;
            private String userEmail;
            private String userName;
            private String businessName;
            private String pan;
            private String gstin;
            private KycStatus kycStatus;
            private String bankAccountId;
            private String commissionTierId;
            private Integer totalLotsSold;

            public Builder sellerId(UUID sellerId) { this.sellerId = sellerId; return this; }
            public Builder userId(UUID userId) { this.userId = userId; return this; }
            public Builder userEmail(String userEmail) { this.userEmail = userEmail; return this; }
            public Builder userName(String userName) { this.userName = userName; return this; }
            public Builder businessName(String businessName) { this.businessName = businessName; return this; }
            public Builder pan(String pan) { this.pan = pan; return this; }
            public Builder gstin(String gstin) { this.gstin = gstin; return this; }
            public Builder kycStatus(KycStatus kycStatus) { this.kycStatus = kycStatus; return this; }
            public Builder bankAccountId(String bankAccountId) { this.bankAccountId = bankAccountId; return this; }
            public Builder commissionTierId(String commissionTierId) { this.commissionTierId = commissionTierId; return this; }
            public Builder totalLotsSold(Integer totalLotsSold) { this.totalLotsSold = totalLotsSold; return this; }

            public SellerResponse build() {
                return new SellerResponse(sellerId, userId, userEmail, userName, businessName, pan, gstin, kycStatus, bankAccountId, commissionTierId, totalLotsSold);
            }
        }
    }
}
