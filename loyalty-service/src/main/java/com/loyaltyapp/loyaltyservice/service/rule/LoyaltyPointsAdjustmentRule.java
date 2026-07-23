package com.loyaltyapp.loyaltyservice.service.rule;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;

public interface LoyaltyPointsAdjustmentRule {
    RuleTypeEnum getSupportedType();
    int adjust(String ruleValue, int calculatedPoints, Customer customer);
}
