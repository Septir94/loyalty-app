package com.app.loyaltyapp;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.exception.TransactionNotEligibleException;
import com.loyaltyapp.loyaltyservice.service.rule.impl.MinAmountRuleHandler;

class MinAmountRuleHandlerTest {
    private final MinAmountRuleHandler handler = new MinAmountRuleHandler();

    @Test
    void shouldThrowException_whenAmountBelowMinimum() {
        Customer customer = new Customer();

        assertThrows(TransactionNotEligibleException.class, () -> {
            handler.validate("10000", 5000L, customer);
        });
    }

    @Test
    void shouldNotThrowException_whenAmountMeetsMinimum() {
        Customer customer = new Customer();

        assertDoesNotThrow(() -> {
            handler.validate("10000", 10000L, customer);
        });
    }

    @Test
    void shouldNotThrowException_whenAmountExceedsMinimum() {
        Customer customer = new Customer();

        assertDoesNotThrow(() -> {
            handler.validate("10000", 50000L, customer);
        });
    }
}
