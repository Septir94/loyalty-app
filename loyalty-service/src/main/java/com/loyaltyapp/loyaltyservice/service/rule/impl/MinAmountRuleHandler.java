package com.loyaltyapp.loyaltyservice.service.rule.impl;

import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.exception.TransactionNotEligibleException;
import com.loyaltyapp.loyaltyservice.service.rule.LoyaltyValidationRule;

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
            throw new TransactionNotEligibleException("Transaction amount is less than the minimum required amount.");
        }
    }

}
