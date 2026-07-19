package com.app.loyaltyapp.exception;

public class TransactionNotEligibleException extends RuntimeException {
    public TransactionNotEligibleException(String message) {
        super(message);
    }

}
