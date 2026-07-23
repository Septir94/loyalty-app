package com.loyaltyapp.loyaltyservice.service;

import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyConfig;

public interface RuleEngineService {
    void validateTransaction(LoyaltyConfig config, Long transactionAmount, Customer customer);
    int adjustPoints(LoyaltyConfig config, int calculatedPoints, Customer customer);
}
