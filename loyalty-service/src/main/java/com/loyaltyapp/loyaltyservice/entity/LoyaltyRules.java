package com.loyaltyapp.loyaltyservice.entity;

import org.springframework.security.core.parameters.P;

import com.loyaltyapp.loyaltyservice.constants.RuleTypeEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loyalty_rules")
public class LoyaltyRules {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RuleTypeEnum ruleType;

    @Column(columnDefinition = "TEXT")
    private String ruleValue;

    private String ruleDescription;

    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "loyalty_config_id")
    private LoyaltyConfig loyaltyConfig;

    // Constructors
    public LoyaltyRules() {
    }

    public LoyaltyRules(RuleTypeEnum ruleType, String ruleValue) {
        this.ruleType = ruleType;
        this.ruleValue = ruleValue;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RuleTypeEnum getRuleType() {
        return ruleType;
    }

    public void setRuleType(RuleTypeEnum ruleType) {
        this.ruleType = ruleType;
    }

    public String getRuleValue() {
        return ruleValue;
    }

    public void setRuleValue(String ruleValue) {
        this.ruleValue = ruleValue;
    }

    public String getRuleDescription() {
        return ruleDescription;
    }

    public void setRuleDescription(String ruleDescription) {
        this.ruleDescription = ruleDescription;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LoyaltyConfig getLoyaltyConfig() {
        return loyaltyConfig;
    }

    public void setLoyaltyConfig(LoyaltyConfig loyaltyConfig) {
        this.loyaltyConfig = loyaltyConfig;
    }
}
