package com.auction.platform.exception;

public class ReservePriceBelowStartingBidException extends RuntimeException {
    public ReservePriceBelowStartingBidException(String message) {
        super(message);
    }
}
