package com.auction.platform.service;

import com.auction.platform.dto.PaymentDTOs;

import java.util.List;
import java.util.UUID;

public interface PaymentService {
    PaymentDTOs.AuctionPaymentResponse generatePaymentRecord(UUID lotId);
    PaymentDTOs.AuctionPaymentResponse processWinnerPayment(UUID winnerUserId, PaymentDTOs.ProcessPaymentRequest request);
    PaymentDTOs.SellerPayoutResponse releaseSellerPayout(UUID lotId);
    PaymentDTOs.AuctionPaymentResponse getPaymentByLotId(UUID lotId);
    List<PaymentDTOs.AuctionPaymentResponse> getWinnerPayments(UUID winnerUserId);
    List<PaymentDTOs.SellerPayoutResponse> getSellerPayouts(UUID sellerUserId);
}
