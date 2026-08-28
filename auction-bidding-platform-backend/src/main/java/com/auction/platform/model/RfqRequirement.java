package com.auction.platform.model;

import com.auction.platform.model.enums.RfqStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "rfq_requirements")
public class RfqRequirement {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "rfq_id", updatable = false, nullable = false)
    private UUID rfqId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private String unit;

    @Column(name = "delivery_by")
    private LocalDate deliveryBy;

    @Column(name = "budget_ceiling")
    private BigDecimal budgetCeiling;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RfqStatus status;

    @Column(name = "is_open")
    private Boolean isOpen;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public RfqRequirement() {}

    public RfqRequirement(UUID rfqId, User buyer, String title, String description, Integer quantity, String unit, LocalDate deliveryBy, BigDecimal budgetCeiling, RfqStatus status, Boolean isOpen, LocalDateTime createdAt) {
        this.rfqId = rfqId;
        this.buyer = buyer;
        this.title = title;
        this.description = description;
        this.quantity = quantity;
        this.unit = unit;
        this.deliveryBy = deliveryBy;
        this.budgetCeiling = budgetCeiling;
        this.status = status;
        this.isOpen = isOpen;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (status == null) status = RfqStatus.OPEN;
        if (isOpen == null) isOpen = true;
    }

    public UUID getRfqId() { return rfqId; }
    public void setRfqId(UUID rfqId) { this.rfqId = rfqId; }

    public User getBuyer() { return buyer; }
    public void setBuyer(User buyer) { this.buyer = buyer; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public LocalDate getDeliveryBy() { return deliveryBy; }
    public void setDeliveryBy(LocalDate deliveryBy) { this.deliveryBy = deliveryBy; }

    public BigDecimal getBudgetCeiling() { return budgetCeiling; }
    public void setBudgetCeiling(BigDecimal budgetCeiling) { this.budgetCeiling = budgetCeiling; }

    public RfqStatus getStatus() { return status; }
    public void setStatus(RfqStatus status) { this.status = status; }

    public Boolean getIsOpen() { return isOpen; }
    public void setIsOpen(Boolean open) { isOpen = open; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID rfqId;
        private User buyer;
        private String title;
        private String description;
        private Integer quantity;
        private String unit;
        private LocalDate deliveryBy;
        private BigDecimal budgetCeiling;
        private RfqStatus status;
        private Boolean isOpen;
        private LocalDateTime createdAt;

        public Builder rfqId(UUID rfqId) { this.rfqId = rfqId; return this; }
        public Builder buyer(User buyer) { this.buyer = buyer; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public Builder unit(String unit) { this.unit = unit; return this; }
        public Builder deliveryBy(LocalDate deliveryBy) { this.deliveryBy = deliveryBy; return this; }
        public Builder budgetCeiling(BigDecimal budgetCeiling) { this.budgetCeiling = budgetCeiling; return this; }
        public Builder status(RfqStatus status) { this.status = status; return this; }
        public Builder isOpen(Boolean isOpen) { this.isOpen = isOpen; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public RfqRequirement build() {
            return new RfqRequirement(rfqId, buyer, title, description, quantity, unit, deliveryBy, budgetCeiling, status, isOpen, createdAt);
        }
    }
}
