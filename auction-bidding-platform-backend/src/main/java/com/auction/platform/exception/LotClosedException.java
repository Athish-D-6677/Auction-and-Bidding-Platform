package com.auction.platform.exception;

public class LotClosedException extends RuntimeException {
    public LotClosedException(String message) {
        super(message);
    }
}
