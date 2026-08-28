package com.auction.platform.dto;

import com.auction.platform.model.enums.DisputeStatus;
import com.auction.platform.model.enums.DisputeType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public class DisputeDTOs {

    public static class RaiseDisputeRequest {
        @NotNull(message = "Lot ID is required")
        private UUID lotId;

        @NotNull(message = "Dispute type is required")
        private DisputeType type;

        @NotBlank(message = "Description is required")
        private String description;

        private String evidenceUrls;

        public RaiseDisputeRequest() {}

        public RaiseDisputeRequest(UUID lotId, DisputeType type, String description, String evidenceUrls) {
            this.lotId = lotId;
            this.type = type;
            this.description = description;
            this.evidenceUrls = evidenceUrls;
        }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public DisputeType getType() { return type; }
        public void setType(DisputeType type) { this.type = type; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getEvidenceUrls() { return evidenceUrls; }
        public void setEvidenceUrls(String evidenceUrls) { this.evidenceUrls = evidenceUrls; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID lotId;
            private DisputeType type;
            private String description;
            private String evidenceUrls;

            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder type(DisputeType type) { this.type = type; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder evidenceUrls(String evidenceUrls) { this.evidenceUrls = evidenceUrls; return this; }

            public RaiseDisputeRequest build() {
                return new RaiseDisputeRequest(lotId, type, description, evidenceUrls);
            }
        }
    }

    public static class ResolveDisputeRequest {
        @NotBlank(message = "Resolution details are required")
        private String resolution;

        public ResolveDisputeRequest() {}

        public ResolveDisputeRequest(String resolution) {
            this.resolution = resolution;
        }

        public String getResolution() { return resolution; }
        public void setResolution(String resolution) { this.resolution = resolution; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String resolution;

            public Builder resolution(String resolution) { this.resolution = resolution; return this; }

            public ResolveDisputeRequest build() {
                return new ResolveDisputeRequest(resolution);
            }
        }
    }

    public static class DisputeResponse {
        private UUID disputeId;
        private UUID lotId;
        private String lotTitle;
        private UUID raisedById;
        private String raisedByName;
        private DisputeType type;
        private String description;
        private String evidenceUrls;
        private DisputeStatus status;
        private String resolution;
        private LocalDateTime resolvedAt;
        private LocalDateTime createdAt;

        public DisputeResponse() {}

        public DisputeResponse(UUID disputeId, UUID lotId, String lotTitle, UUID raisedById, String raisedByName, DisputeType type, String description, String evidenceUrls, DisputeStatus status, String resolution, LocalDateTime resolvedAt, LocalDateTime createdAt) {
            this.disputeId = disputeId;
            this.lotId = lotId;
            this.lotTitle = lotTitle;
            this.raisedById = raisedById;
            this.raisedByName = raisedByName;
            this.type = type;
            this.description = description;
            this.evidenceUrls = evidenceUrls;
            this.status = status;
            this.resolution = resolution;
            this.resolvedAt = resolvedAt;
            this.createdAt = createdAt;
        }

        public UUID getDisputeId() { return disputeId; }
        public void setDisputeId(UUID disputeId) { this.disputeId = disputeId; }

        public UUID getLotId() { return lotId; }
        public void setLotId(UUID lotId) { this.lotId = lotId; }

        public String getLotTitle() { return lotTitle; }
        public void setLotTitle(String lotTitle) { this.lotTitle = lotTitle; }

        public UUID getRaisedById() { return raisedById; }
        public void setRaisedById(UUID raisedById) { this.raisedById = raisedById; }

        public String getRaisedByName() { return raisedByName; }
        public void setRaisedByName(String raisedByName) { this.raisedByName = raisedByName; }

        public DisputeType getType() { return type; }
        public void setType(DisputeType type) { this.type = type; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getEvidenceUrls() { return evidenceUrls; }
        public void setEvidenceUrls(String evidenceUrls) { this.evidenceUrls = evidenceUrls; }

        public DisputeStatus getStatus() { return status; }
        public void setStatus(DisputeStatus status) { this.status = status; }

        public String getResolution() { return resolution; }
        public void setResolution(String resolution) { this.resolution = resolution; }

        public LocalDateTime getResolvedAt() { return resolvedAt; }
        public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private UUID disputeId;
            private UUID lotId;
            private String lotTitle;
            private UUID raisedById;
            private String raisedByName;
            private DisputeType type;
            private String description;
            private String evidenceUrls;
            private DisputeStatus status;
            private String resolution;
            private LocalDateTime resolvedAt;
            private LocalDateTime createdAt;

            public Builder disputeId(UUID disputeId) { this.disputeId = disputeId; return this; }
            public Builder lotId(UUID lotId) { this.lotId = lotId; return this; }
            public Builder lotTitle(String lotTitle) { this.lotTitle = lotTitle; return this; }
            public Builder raisedById(UUID raisedById) { this.raisedById = raisedById; return this; }
            public Builder raisedByName(String raisedByName) { this.raisedByName = raisedByName; return this; }
            public Builder type(DisputeType type) { this.type = type; return this; }
            public Builder description(String description) { this.description = description; return this; }
            public Builder evidenceUrls(String evidenceUrls) { this.evidenceUrls = evidenceUrls; return this; }
            public Builder status(DisputeStatus status) { this.status = status; return this; }
            public Builder resolution(String resolution) { this.resolution = resolution; return this; }
            public Builder resolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; return this; }
            public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

            public DisputeResponse build() {
                return new DisputeResponse(disputeId, lotId, lotTitle, raisedById, raisedByName, type, description, evidenceUrls, status, resolution, resolvedAt, createdAt);
            }
        }
    }
}
