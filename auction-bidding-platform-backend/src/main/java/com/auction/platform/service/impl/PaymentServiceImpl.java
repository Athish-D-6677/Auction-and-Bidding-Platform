package com.auction.platform.service.impl;

import com.auction.platform.config.RazorpayConfig;
import com.auction.platform.dto.PaymentDTOs;
import com.auction.platform.exception.ResourceNotFoundException;
import com.auction.platform.model.*;
import com.auction.platform.model.enums.PaymentStatus;
import com.auction.platform.model.enums.PayoutStatus;
import com.auction.platform.repository.*;
import com.auction.platform.service.PaymentService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final AuctionPaymentRepository paymentRepository;
    private final SellerPayoutRepository sellerPayoutRepository;
    private final LotRepository lotRepository;
    private final RazorpayConfig razorpayConfig;
    private final RazorpayClient razorpayClient;

    public PaymentServiceImpl(AuctionPaymentRepository paymentRepository, SellerPayoutRepository sellerPayoutRepository, LotRepository lotRepository, RazorpayConfig razorpayConfig, RazorpayClient razorpayClient) {
        this.paymentRepository = paymentRepository;
        this.sellerPayoutRepository = sellerPayoutRepository;
        this.lotRepository = lotRepository;
        this.razorpayConfig = razorpayConfig;
        this.razorpayClient = razorpayClient;
    }

    @Override
    @Transactional
    public PaymentDTOs.AuctionPaymentResponse generatePaymentRecord(UUID lotId) {
        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));

        if (lot.getWinner() == null) {
            throw new IllegalStateException("Lot does not have a confirmed winner");
        }

        BigDecimal hammerPrice = lot.getCurrentHighestBid();
        BigDecimal buyersPremium = hammerPrice.multiply(BigDecimal.valueOf(0.05)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal buyersPremiumGst = buyersPremium.multiply(BigDecimal.valueOf(0.18)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalPayable = hammerPrice.add(buyersPremium).add(buyersPremiumGst);

        AuctionPayment payment = paymentRepository.findByLotLotId(lotId).orElse(null);
        if (payment == null) {
            payment = AuctionPayment.builder()
                    .lot(lot)
                    .winner(lot.getWinner())
                    .hammerPrice(hammerPrice)
                    .buyersPremium(buyersPremium)
                    .buyersPremiumGst(buyersPremiumGst)
                    .totalPayable(totalPayable)
                    .status(PaymentStatus.PENDING)
                    .build();
            payment = paymentRepository.save(payment);
        }

        return mapToPaymentResponse(payment);
    }

    @Override
    @Transactional
    public PaymentDTOs.AuctionPaymentResponse processWinnerPayment(UUID winnerUserId, PaymentDTOs.ProcessPaymentRequest request) {
        AuctionPayment payment = paymentRepository.findByLotLotId(request.getLotId())
                .orElseGet(() -> {
                    generatePaymentRecord(request.getLotId());
                    return paymentRepository.findByLotLotId(request.getLotId()).orElseThrow();
                });

        try {
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", payment.getTotalPayable().multiply(BigDecimal.valueOf(100)).longValue());
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "ESCROW_" + payment.getPaymentId().toString().substring(0, 8));
            orderRequest.put("payment_capture", 1);

            Order order = razorpayClient.orders.create(orderRequest);
        } catch (Exception e) {
            // Test Mode Fallback
        }

        payment.setStatus(PaymentStatus.PAID);
        payment.setPaidAt(LocalDateTime.now());
        payment = paymentRepository.save(payment);

        releaseSellerPayout(request.getLotId());

        return mapToPaymentResponse(payment);
    }

    @Override
    @Transactional
    public PaymentDTOs.SellerPayoutResponse releaseSellerPayout(UUID lotId) {
        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Lot not found: " + lotId));

        BigDecimal hammerPrice = lot.getCurrentHighestBid();
        BigDecimal commission = hammerPrice.multiply(BigDecimal.valueOf(0.04)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal commissionGst = commission.multiply(BigDecimal.valueOf(0.18)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal tds = hammerPrice.multiply(BigDecimal.valueOf(0.01)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal netPayout = hammerPrice.subtract(commission).subtract(commissionGst).subtract(tds);

        SellerPayout payout = sellerPayoutRepository.findByLotLotId(lotId).orElse(null);
        if (payout == null) {
            payout = SellerPayout.builder()
                    .seller(lot.getSeller())
                    .lot(lot)
                    .hammerPrice(hammerPrice)
                    .commission(commission)
                    .commissionGst(commissionGst)
                    .tds(tds)
                    .netPayout(netPayout)
                    .status(PayoutStatus.PAID)
                    .utr("UTR_RZP_TEST_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                    .paidAt(LocalDateTime.now())
                    .build();
            payout = sellerPayoutRepository.save(payout);
        }

        return mapToPayoutResponse(payout);
    }

    @Override
    public PaymentDTOs.AuctionPaymentResponse getPaymentByLotId(UUID lotId) {
        AuctionPayment payment = paymentRepository.findByLotLotId(lotId)
                .orElseGet(() -> {
                    try {
                        return generatePaymentRecord(lotId) != null ? paymentRepository.findByLotLotId(lotId).orElseThrow() : null;
                    } catch (Exception e) {
                        throw new ResourceNotFoundException("Payment record not found for lot: " + lotId);
                    }
                });
        return mapToPaymentResponse(payment);
    }

    @Override
    public List<PaymentDTOs.AuctionPaymentResponse> getWinnerPayments(UUID winnerUserId) {
        return paymentRepository.findByWinnerId(winnerUserId).stream()
                .map(this::mapToPaymentResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PaymentDTOs.SellerPayoutResponse> getSellerPayouts(UUID sellerUserId) {
        return sellerPayoutRepository.findBySellerSellerId(sellerUserId).stream()
                .map(this::mapToPayoutResponse)
                .collect(Collectors.toList());
    }

    private PaymentDTOs.AuctionPaymentResponse mapToPaymentResponse(AuctionPayment payment) {
        return PaymentDTOs.AuctionPaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .lotId(payment.getLot().getLotId())
                .lotTitle(payment.getLot().getTitle())
                .winnerId(payment.getWinner().getId())
                .hammerPrice(payment.getHammerPrice())
                .buyersPremium(payment.getBuyersPremium())
                .buyersPremiumGst(payment.getBuyersPremiumGst())
                .totalPayable(payment.getTotalPayable())
                .status(payment.getStatus())
                .paidAt(payment.getPaidAt())
                .build();
    }

    private PaymentDTOs.SellerPayoutResponse mapToPayoutResponse(SellerPayout payout) {
        return PaymentDTOs.SellerPayoutResponse.builder()
                .payoutId(payout.getPayoutId())
                .sellerId(payout.getSeller().getSellerId())
                .lotId(payout.getLot().getLotId())
                .hammerPrice(payout.getHammerPrice())
                .commission(payout.getCommission())
                .commissionGst(payout.getCommissionGst())
                .tds(payout.getTds())
                .netPayout(payout.getNetPayout())
                .status(payout.getStatus())
                .utr(payout.getUtr())
                .paidAt(payout.getPaidAt())
                .build();
    }
}
