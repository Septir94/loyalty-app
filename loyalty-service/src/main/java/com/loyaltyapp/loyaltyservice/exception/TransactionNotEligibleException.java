package com.loyaltyapp.loyaltyservice.exception;

public class TransactionNotEligibleException extends RuntimeException {
    public TransactionNotEligibleException(String message) {
        super(message);
    }

}
