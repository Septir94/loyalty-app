package com.app.loyaltyapp.service.rule.impl;

import org.springframework.stereotype.Service;

import com.app.loyaltyapp.constants.RuleTypeEnum;
import com.app.loyaltyapp.entity.Customer;
import com.app.loyaltyapp.service.rule.LoyaltyValidationRule;

@Service
public class MinAmountRuleHandler implements LoyaltyValidationRule {
    @Override
    public RuleTypeEnum getSupportedType() {
        return RuleTypeEnum.MIN_TRANSACTION_AMOUNT;
    }

    @Override
    public void validate(String ruleValue, Long transactionAmount, Customer customer) {
        Long minAmount = Long.parseLong(ruleValue);
        if (transactionAmount < minAmount) {
            throw new IllegalArgumentException("Transaction amount is less than the minimum required amount.");
        }
    }

}
