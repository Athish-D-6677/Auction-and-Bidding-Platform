package com.auction.platform.controller;

import com.auction.platform.dto.DisputeDTOs;
import com.auction.platform.model.enums.DisputeStatus;
import com.auction.platform.service.DisputeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/disputes")
@Tag(name = "Dispute Resolution", description = "Raise disputes, submit seller responses, and admin resolution APIs")
public class DisputeController {

    private final DisputeService disputeService;

    public DisputeController(DisputeService disputeService) {
        this.disputeService = disputeService;
    }

    @PostMapping
    @Operation(summary = "Raise a new dispute for a lot")
    public ResponseEntity<DisputeDTOs.DisputeResponse> raiseDispute(
            @RequestParam UUID userId,
            @Valid @RequestBody DisputeDTOs.RaiseDisputeRequest request) {
        DisputeDTOs.DisputeResponse response = disputeService.raiseDispute(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/respond")
    @Operation(summary = "Submit seller response to a raised dispute")
    public ResponseEntity<DisputeDTOs.DisputeResponse> sellerRespond(
            @PathVariable UUID id,
            @RequestBody String responseText) {
        return ResponseEntity.ok(disputeService.sellerRespond(id, responseText));
    }

    @PostMapping("/{id}/resolve")
    @Operation(summary = "Admin resolution for dispute")
    public ResponseEntity<DisputeDTOs.DisputeResponse> adminResolve(
            @PathVariable UUID id,
            @Valid @RequestBody DisputeDTOs.ResolveDisputeRequest request) {
        return ResponseEntity.ok(disputeService.adminResolve(id, request));
    }

    @GetMapping
    @Operation(summary = "List disputes (filtered by status or all)")
    public ResponseEntity<List<DisputeDTOs.DisputeResponse>> getDisputes(@RequestParam(required = false) DisputeStatus status) {
        return ResponseEntity.ok(disputeService.getDisputesByStatus(status));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get disputes raised by user")
    public ResponseEntity<List<DisputeDTOs.DisputeResponse>> getUserDisputes(@PathVariable UUID userId) {
        return ResponseEntity.ok(disputeService.getUserDisputes(userId));
    }
}
