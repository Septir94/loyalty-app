package com.app.loyaltyapp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.service.rule.impl.MaxPointsRuleHandler;

class MaxPointsRuleHandlerTest {
    private final MaxPointsRuleHandler handler = new MaxPointsRuleHandler();

    @ParameterizedTest
    @CsvSource({
        "10, 15, 10",
        "10, 5, 5",
        "10, 10, 10"
    })
    void shouldAdjustPointsCorrectly(String maxPoints, int calculatedPoints, int expectedResult) {
        Customer customer = new Customer();

        int result = handler.adjust(maxPoints, calculatedPoints, customer);

        assertEquals(expectedResult, result);
    }
}
