package com.app.loyaltyapp.service;

import com.app.loyaltyapp.entity.Customer;
import com.app.loyaltyapp.entity.LoyaltyConfig;

public interface RuleEngineService {
    void validateTransaction(LoyaltyConfig config, Long transactionAmount, Customer customer);
    int adjustPoints(LoyaltyConfig config, int calculatedPoints, Customer customer);
}
