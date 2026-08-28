package com.auction.platform.util;

import com.auction.platform.model.*;
import com.auction.platform.model.enums.*;
import com.auction.platform.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final SellerRepository sellerRepository;
    private final LotRepository lotRepository;
    private final EmdAccountRepository emdAccountRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, SellerRepository sellerRepository, LotRepository lotRepository, EmdAccountRepository emdAccountRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.sellerRepository = sellerRepository;
        this.lotRepository = lotRepository;
        this.emdAccountRepository = emdAccountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            return;
        }

        String encodedPwd = passwordEncoder.encode("password123");

        // 1. Seed Users
        User admin = User.builder()
                .email("admin@bidbazaar.com")
                .password(encodedPwd)
                .name("Victoria Vance")
                .phone("+1 800-555-0199")
                .role(Role.ADMIN)
                .kycStatus(KycStatus.APPROVED)
                .build();
        admin = userRepository.save(admin);

        User sellerUser = User.builder()
                .email("seller@bidbazaar.com")
                .password(encodedPwd)
                .name("Arthur Pendelton")
                .phone("+1 800-555-0144")
                .role(Role.SELLER)
                .kycStatus(KycStatus.APPROVED)
                .build();
        sellerUser = userRepository.save(sellerUser);

        User bidderUser = User.builder()
                .email("bidder@bidbazaar.com")
                .password(encodedPwd)
                .name("Elena Rostova")
                .phone("+1 800-555-0188")
                .role(Role.BIDDER)
                .kycStatus(KycStatus.APPROVED)
                .build();
        bidderUser = userRepository.save(bidderUser);

        User auctioneerUser = User.builder()
                .email("auctioneer@bidbazaar.com")
                .password(encodedPwd)
                .name("Captain Marcus Sterling")
                .phone("+1 800-555-0122")
                .role(Role.AUCTIONEER)
                .kycStatus(KycStatus.APPROVED)
                .build();
        auctioneerUser = userRepository.save(auctioneerUser);

        // 2. Seed Seller Profile
        Seller seller = Seller.builder()
                .user(sellerUser)
                .businessName("Apex Heavy Industries Ltd")
                .pan("ABCDE1234F")
                .gstin("27ABCDE1234F1Z5")
                .kycStatus(KycStatus.APPROVED)
                .bankAccountId("ACC_9876543210")
                .commissionTierId("TIER_GOLD")
                .totalLotsSold(28)
                .build();
        seller = sellerRepository.save(seller);

        // 3. Seed Sample Lots
        LocalDateTime now = LocalDateTime.now();

        Lot lot1 = Lot.builder()
                .seller(seller)
                .title("1964 Rolex Submariner Ref. 5513 Vintage Diver Watch")
                .description("Extremely rare vintage dive watch featuring original meters-first matte dial, unpolished stainless steel oyster case, and beautifully aged tritium hour plots with matching hand patina. Complete with original provenance certificate.")
                .categoryId("Horology & Watches")
                .itemCondition(ItemCondition.VERY_GOOD)
                .auctionType(AuctionType.ENGLISH)
                .startingBid(BigDecimal.valueOf(18500.00))
                .reservePrice(BigDecimal.valueOf(25000.00))
                .emdRequired(BigDecimal.valueOf(1000.00))
                .status(LotStatus.ACTIVE)
                .startAt(now.minusDays(1))
                .endAt(now.plusHours(48))
                .currentHighestBid(BigDecimal.valueOf(22400.00))
                .extensionCount(0)
                .build();
        lotRepository.save(lot1);

        Lot lot2 = Lot.builder()
                .seller(seller)
                .title("2021 Caterpillar 320 Next Gen Hydraulic Excavator")
                .description("Low-hour heavy excavator (1,840 operating hours), equipped with Grade with 2D, Payload, and E-Fence systems. Fully serviced under Cat Customer Value Agreement.")
                .categoryId("Heavy Machinery")
                .itemCondition(ItemCondition.LIKE_NEW)
                .auctionType(AuctionType.RESERVE)
                .startingBid(BigDecimal.valueOf(95000.00))
                .reservePrice(BigDecimal.valueOf(110000.00))
                .emdRequired(BigDecimal.valueOf(5000.00))
                .status(LotStatus.ACTIVE)
                .startAt(now.minusDays(2))
                .endAt(now.plusHours(12))
                .currentHighestBid(BigDecimal.valueOf(104000.00))
                .extensionCount(0)
                .build();
        lotRepository.save(lot2);

        Lot lot3 = Lot.builder()
                .seller(seller)
                .title("Industrial CNC Laser Cutting System 6kW Fiber")
                .description("Bystronic ByStar Fiber 3015 high-speed 6kW laser cutter. Includes automated sheet loading exchange table, light safety curtains, and dust extractor unit.")
                .categoryId("Industrial Machinery")
                .itemCondition(ItemCondition.VERY_GOOD)
                .auctionType(AuctionType.DUTCH)
                .startingBid(BigDecimal.valueOf(68000.00))
                .reservePrice(BigDecimal.valueOf(50000.00))
                .emdRequired(BigDecimal.valueOf(2500.00))
                .status(LotStatus.ACTIVE)
                .startAt(now.minusDays(1))
                .endAt(now.plusHours(24))
                .currentHighestBid(BigDecimal.valueOf(68000.00))
                .extensionCount(0)
                .build();
        lotRepository.save(lot3);

        Lot lot4 = Lot.builder()
                .seller(seller)
                .title("Lot of 500 Modern Ergonomic Task Chairs (Herman Miller Aeron)")
                .description("Bulk corporate liquidate inventory of Herman Miller Aeron Size B chairs in Carbon finish. Fully adjustable posturefit SL, tilt limiter, and multi-surface casters.")
                .categoryId("Commercial Assets")
                .itemCondition(ItemCondition.LIKE_NEW)
                .auctionType(AuctionType.SEALED)
                .startingBid(BigDecimal.valueOf(45000.00))
                .reservePrice(BigDecimal.valueOf(55000.00))
                .emdRequired(BigDecimal.valueOf(2000.00))
                .status(LotStatus.ACTIVE)
                .startAt(now.minusDays(3))
                .endAt(now.plusHours(72))
                .currentHighestBid(BigDecimal.valueOf(52000.00))
                .extensionCount(0)
                .build();
        lotRepository.save(lot4);

        // 4. Seed EMD Account
        EmdAccount emd = EmdAccount.builder()
                .bidder(bidderUser)
                .lot(lot1)
                .amount(BigDecimal.valueOf(5000.00))
                .razorpayVaId("VA_RZP_DEFAULT01")
                .status(EmdStatus.CONFIRMED)
                .depositedAt(now.minusDays(2))
                .build();
        emdAccountRepository.save(emd);
    }
}
