package com.auction.platform.model;

import com.auction.platform.model.enums.KycStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "sellers")
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "seller_id", updatable = false, nullable = false)
    private UUID sellerId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    private String pan;
    private String gstin;

    @Enumerated(EnumType.STRING)
    @Column(name = "kyc_status", nullable = false)
    private KycStatus kycStatus;

    @Column(name = "bank_account_id")
    private String bankAccountId;

    @Column(name = "commission_tier_id")
    private String commissionTierId;

    @Column(name = "total_lots_sold")
    private Integer totalLotsSold;

    public Seller() {}

    public Seller(UUID sellerId, User user, String businessName, String pan, String gstin, KycStatus kycStatus, String bankAccountId, String commissionTierId, Integer totalLotsSold) {
        this.sellerId = sellerId;
        this.user = user;
        this.businessName = businessName;
        this.pan = pan;
        this.gstin = gstin;
        this.kycStatus = kycStatus;
        this.bankAccountId = bankAccountId;
        this.commissionTierId = commissionTierId;
        this.totalLotsSold = totalLotsSold;
    }

    @PrePersist
    protected void onCreate() {
        if (kycStatus == null) kycStatus = KycStatus.PENDING;
        if (totalLotsSold == null) totalLotsSold = 0;
    }

    public UUID getSellerId() { return sellerId; }
    public void setSellerId(UUID sellerId) { this.sellerId = sellerId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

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
        private User user;
        private String businessName;
        private String pan;
        private String gstin;
        private KycStatus kycStatus;
        private String bankAccountId;
        private String commissionTierId;
        private Integer totalLotsSold;

        public Builder sellerId(UUID sellerId) { this.sellerId = sellerId; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder businessName(String businessName) { this.businessName = businessName; return this; }
        public Builder pan(String pan) { this.pan = pan; return this; }
        public Builder gstin(String gstin) { this.gstin = gstin; return this; }
        public Builder kycStatus(KycStatus kycStatus) { this.kycStatus = kycStatus; return this; }
        public Builder bankAccountId(String bankAccountId) { this.bankAccountId = bankAccountId; return this; }
        public Builder commissionTierId(String commissionTierId) { this.commissionTierId = commissionTierId; return this; }
        public Builder totalLotsSold(Integer totalLotsSold) { this.totalLotsSold = totalLotsSold; return this; }

        public Seller build() {
            return new Seller(sellerId, user, businessName, pan, gstin, kycStatus, bankAccountId, commissionTierId, totalLotsSold);
        }
    }
}
