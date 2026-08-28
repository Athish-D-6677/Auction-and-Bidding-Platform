package com.auction.platform.controller;

import com.auction.platform.dto.PaymentDTOs;
import com.auction.platform.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
@Tag(name = "Payments & Escrow", description = "Winner checkout, invoice generation, and seller payout settlement APIs")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/winner")
    @Operation(summary = "Process winning bidder payment via Escrow")
    public ResponseEntity<PaymentDTOs.AuctionPaymentResponse> processWinnerPayment(
            @RequestParam UUID winnerUserId,
            @Valid @RequestBody PaymentDTOs.ProcessPaymentRequest request) {
        return ResponseEntity.ok(paymentService.processWinnerPayment(winnerUserId, request));
    }

    @PostMapping("/seller-payout")
    @Operation(summary = "Release funds to seller payout account")
    public ResponseEntity<PaymentDTOs.SellerPayoutResponse> releaseSellerPayout(@RequestParam UUID lotId) {
        return ResponseEntity.ok(paymentService.releaseSellerPayout(lotId));
    }

    @GetMapping("/lot/{lotId}")
    @Operation(summary = "Get invoice breakdown for winning lot")
    public ResponseEntity<PaymentDTOs.AuctionPaymentResponse> getPaymentByLotId(@PathVariable UUID lotId) {
        return ResponseEntity.ok(paymentService.getPaymentByLotId(lotId));
    }

    @GetMapping("/my-payments")
    @Operation(summary = "Get winner payment history for current user")
    public ResponseEntity<List<PaymentDTOs.AuctionPaymentResponse>> getMyPayments(@RequestParam UUID winnerUserId) {
        return ResponseEntity.ok(paymentService.getWinnerPayments(winnerUserId));
    }

    @GetMapping("/seller-payouts")
    @Operation(summary = "Get seller payout ledger")
    public ResponseEntity<List<PaymentDTOs.SellerPayoutResponse>> getSellerPayouts(@RequestParam UUID sellerUserId) {
        return ResponseEntity.ok(paymentService.getSellerPayouts(sellerUserId));
    }
}
