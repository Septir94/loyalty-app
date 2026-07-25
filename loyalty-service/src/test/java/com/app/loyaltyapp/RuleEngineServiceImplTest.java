package com.app.loyaltyapp;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyConfig;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyRules;
import com.loyaltyapp.loyaltyservice.exception.TransactionNotEligibleException;
import com.loyaltyapp.loyaltyservice.service.impl.RuleEngineServiceImpl;
import com.loyaltyapp.loyaltyservice.service.rule.impl.MinAmountRuleHandler;

@ExtendWith(MockitoExtension.class)
class RuleEngineServiceImplTest {
private RuleEngineServiceImpl ruleEngineService;

    @BeforeEach
    void setUp() {
        MinAmountRuleHandler minAmountHandler = new MinAmountRuleHandler();
        ruleEngineService = new RuleEngineServiceImpl(
                List.of(minAmountHandler),
                List.of()
        );
    }

    @Test
    void shouldThrowException_whenActiveRuleViolated() {
        LoyaltyRules rule = new LoyaltyRules(RuleTypeEnum.MIN_TRANSACTION_AMOUNT, "10000");
        rule.setActive(true);

        LoyaltyConfig config = new LoyaltyConfig();
        config.setRules(List.of(rule));

        Customer customer = new Customer();

        assertThrows(TransactionNotEligibleException.class, () -> {
            ruleEngineService.validateTransaction(config, 5000L, customer);
        });
    }

    @Test
    void shouldSkipRule_whenRuleIsInactive() {
        LoyaltyRules rule = new LoyaltyRules(RuleTypeEnum.MIN_TRANSACTION_AMOUNT, "10000");
        rule.setActive(false); // rule nonaktif

        LoyaltyConfig config = new LoyaltyConfig();
        config.setRules(List.of(rule));

        Customer customer = new Customer();

        // Tidak boleh throw exception meski amount di bawah minimum,
        // karena rule-nya nonaktif
        ruleEngineService.validateTransaction(config, 5000L, customer);
    }
}
