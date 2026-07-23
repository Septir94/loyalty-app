package com.loyaltyapp.loyaltyservice.service.rule;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;

public interface LoyaltyValidationRule {
RuleTypeEnum getSupportedType();
    void validate(String ruleValue, Long transactionAmount, Customer customer);
}
