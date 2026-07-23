package com.loyaltyapp.loyaltyservice.service.rule.impl;

import org.springframework.stereotype.Component;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.service.rule.LoyaltyPointsAdjustmentRule;

@Component
public class MaxPointsRuleHandler implements LoyaltyPointsAdjustmentRule {

    @Override
    public RuleTypeEnum getSupportedType() {
        return RuleTypeEnum.MAX_POINTS_PER_TRANSACTION;
    }

    @Override
    public int adjust(String ruleValue, int calculatedPoints, Customer customer) {
        int maxPoints = Integer.parseInt(ruleValue);
        return Math.min(calculatedPoints, maxPoints);
    }

}
