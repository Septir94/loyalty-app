package com.loyaltyapp.loyaltyservice.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loyalty_configs")
public class LoyaltyConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(nullable = false)
    private Long amountPerPoint;  

    @OneToMany(mappedBy = "loyaltyConfig", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LoyaltyRules> rules = new ArrayList<>();

    // Constructors
    public LoyaltyConfig() {
    }

    public LoyaltyConfig(Store store) {
        this.store = store;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public List<LoyaltyRules> getRules() {
        return rules;
    }

    public void setRules(List<LoyaltyRules> rules) {
        this.rules = rules;
    }
    public Long getAmountPerPoint() {
        return amountPerPoint;
    }

    public void setAmountPerPoint(Long amountPerPoint) {
        this.amountPerPoint = amountPerPoint;
    }

    public void addRule(LoyaltyRules rule) {
        rules.add(rule);
        rule.setLoyaltyConfig(this); // otomatis set balik, nggak mungkin lupa
    }
}
