package com.auction.platform.dto;

import com.auction.platform.model.enums.RfqStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class RfqDTOs {

    public static class CreateRfqRequest {
        @NotBlank(message = "Title is required")
        private String title;

        private String description;

        @NotNull(message = "Quantity is required")
        @Positive
        private Integer quantity;

        @NotBlank(message = "Unit is required")
        private String unit;

        private LocalDate deliveryBy;
        private BigDecimal budgetCeiling;

        public CreateRfqRequest() {}

        public CreateRfqRequest(String title, String description, Integer quantity, String unit, LocalDate deliveryBy, BigDecimal budgetCeiling) {
            this.title = title;
            this.description = description;
            this.quantity = quantity;
            this.unit = unit;
            this.deliveryBy = deliveryBy;
            this.budgetCeiling = budgetCeiling;
        }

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

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String title;
            private String description;
            private Integer quantity;
            private String unit;
            private LocalDate deliveryBy;
            private BigDecimal budgetCeiling;

            public Builder title(String title) { this.title = title; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
            public Builder unit(String unit) { this.unit = unit; return this; }
            public Builder deliveryBy(LocalDate deliveryBy) { this.deliveryBy = deliveryBy; return this; }
            public Builder budgetCeiling(BigDecimal budgetCeiling) { this.budgetCeiling = budgetCeiling; return this; }

            public CreateRfqRequest build() {
                return new CreateRfqRequest(title, description, quantity, unit, deliveryBy, budgetCeiling);
            }
        }
    }

    public static class RfqResponse {
        private UUID rfqId;
        private UUID buyerId;
        private String buyerName;
        private String title;
        private String description;
        private Integer quantity;
        private String unit;
        private LocalDate deliveryBy;
        private BigDecimal budgetCeiling;
        private RfqStatus status;
        private Boolean isOpen;
        private LocalDateTime createdAt;

        public RfqResponse() {}

        public RfqResponse(UUID rfqId, UUID buyerId, String buyerName, String title, String description, Integer quantity, String unit, LocalDate deliveryBy, BigDecimal budgetCeiling, RfqStatus status, Boolean isOpen, LocalDateTime createdAt) {
            this.rfqId = rfqId;
            this.buyerId = buyerId;
            this.buyerName = buyerName;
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

        public UUID getRfqId() { return rfqId; }
        public void setRfqId(UUID rfqId) { this.rfqId = rfqId; }

        public UUID getBuyerId() { return buyerId; }
        public void setBuyerId(UUID buyerId) { this.buyerId = buyerId; }

        public String getBuyerName() { return buyerName; }
        public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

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
            private UUID buyerId;
            private String buyerName;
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
            public Builder buyerId(UUID buyerId) { this.buyerId = buyerId; return this; }
            public Builder buyerName(String buyerName) { this.buyerName = buyerName; return this; }
            public Builder title(String title) { this.title = title; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
            public Builder unit(String unit) { this.unit = unit; return this; }
            public Builder deliveryBy(LocalDate deliveryBy) { this.deliveryBy = deliveryBy; return this; }
            public Builder budgetCeiling(BigDecimal budgetCeiling) { this.budgetCeiling = budgetCeiling; return this; }
            public Builder status(RfqStatus status) { this.status = status; return this; }
            public Builder isOpen(Boolean isOpen) { this.isOpen = isOpen; return this; }
            public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

            public RfqResponse build() {
                return new RfqResponse(rfqId, buyerId, buyerName, title, description, quantity, unit, deliveryBy, budgetCeiling, status, isOpen, createdAt);
            }
        }
    }
}
