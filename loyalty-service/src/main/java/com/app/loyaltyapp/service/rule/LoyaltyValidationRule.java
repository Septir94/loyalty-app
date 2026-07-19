package com.app.loyaltyapp.service.rule;

import com.app.loyaltyapp.constants.RuleTypeEnum;
import com.app.loyaltyapp.entity.Customer;

public interface LoyaltyValidationRule {
RuleTypeEnum getSupportedType();
    void validate(String ruleValue, Long transactionAmount, Customer customer);
}
