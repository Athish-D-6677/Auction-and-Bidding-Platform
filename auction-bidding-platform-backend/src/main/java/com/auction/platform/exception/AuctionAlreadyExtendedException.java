package com.auction.platform.exception;

public class AuctionAlreadyExtendedException extends RuntimeException {
    public AuctionAlreadyExtendedException(String message) {
        super(message);
    }
}
