package com.loyaltyapp.loyaltyservice.service.rule.impl;

import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.exception.TransactionNotEligibleException;
import com.loyaltyapp.loyaltyservice.service.rule.LoyaltyValidationRule;
import com.loyaltyapp.loyaltyservice.util.MessageResolver;

@Service
public class MinAmountRuleHandler implements LoyaltyValidationRule {
    private final MessageResolver messageResolver = new MessageResolver();

    @Override
    public RuleTypeEnum getSupportedType() {
        return RuleTypeEnum.MIN_TRANSACTION_AMOUNT;
    }

    @Override
    public void validate(String ruleValue, Long transactionAmount, Customer customer) {
        Long minAmount = Long.parseLong(ruleValue);
        if (transactionAmount < minAmount) {
            throw new TransactionNotEligibleException(messageResolver.get("errors.transaction.minimum.amount"));
        }
    }

}
