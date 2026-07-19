package com.app.loyaltyapp.service.rule;

import com.app.loyaltyapp.constants.RuleTypeEnum;
import com.app.loyaltyapp.entity.Customer;

public interface LoyaltyPointsAdjustmentRule {
    RuleTypeEnum getSupportedType();
    int adjust(String ruleValue, int calculatedPoints, Customer customer);
}
