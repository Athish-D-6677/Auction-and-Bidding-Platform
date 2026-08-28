package com.auction.platform.exception;

public class PaymentDeadlineExpiredException extends RuntimeException {
    public PaymentDeadlineExpiredException(String message) {
        super(message);
    }
}
