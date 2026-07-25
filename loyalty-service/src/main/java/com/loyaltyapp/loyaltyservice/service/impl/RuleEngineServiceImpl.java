package com.loyaltyapp.loyaltyservice.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyConfig;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyRules;
import com.loyaltyapp.loyaltyservice.service.RuleEngineService;
import com.loyaltyapp.loyaltyservice.service.rule.LoyaltyPointsAdjustmentRule;
import com.loyaltyapp.loyaltyservice.service.rule.LoyaltyValidationRule;

@Service
public class RuleEngineServiceImpl implements RuleEngineService {
    private final Map<RuleTypeEnum, LoyaltyValidationRule> validationHandlers;
    private final Map<RuleTypeEnum, LoyaltyPointsAdjustmentRule> adjustmentHandlers;

    public RuleEngineServiceImpl(
            List<LoyaltyValidationRule> validationRules,
            List<LoyaltyPointsAdjustmentRule> adjustmentRules) {
        this.validationHandlers = validationRules.stream()
                .collect(Collectors.toMap(LoyaltyValidationRule::getSupportedType, h -> h));
        this.adjustmentHandlers = adjustmentRules.stream()
                .collect(Collectors.toMap(LoyaltyPointsAdjustmentRule::getSupportedType, h -> h));
    }

    @Override
    public void validateTransaction(LoyaltyConfig config, Long transactionAmount, Customer customer) {
        getActiveRules(config, validationHandlers.keySet())
                .forEach(rule -> {
                    LoyaltyValidationRule handler = validationHandlers.get(rule.getRuleType());
                    if (handler != null) {
                        handler.validate(rule.getRuleValue(), transactionAmount, customer);
                    }
                });
    }

    @Override
    public int adjustPoints(LoyaltyConfig config, int calculatedPoints, Customer customer) {
        int result = calculatedPoints;
        for (LoyaltyRules rule : getActiveRules(config, adjustmentHandlers.keySet())) {
            LoyaltyPointsAdjustmentRule handler = adjustmentHandlers.get(rule.getRuleType());
            if (handler != null) {
                result = handler.adjust(rule.getRuleValue(), result, customer);
            }
        }
        return result;
    }

    private List<LoyaltyRules> getActiveRules(LoyaltyConfig config, Set<RuleTypeEnum> supportedTypes) {
        return config.getRules().stream()
                .filter(LoyaltyRules::isActive)
                .filter(rule -> supportedTypes.contains(rule.getRuleType()))
                .toList();
    }
}
