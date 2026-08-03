package com.loyaltyapp.loyaltyservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateStoreRequest {
    @NotBlank
    private String name;

    @NotNull
    @Positive
    private Long amountPerPoint;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getAmountPerPoint() {
        return amountPerPoint;
    }

    public void setAmountPerPoint(Long amountPerPoint) {
        this.amountPerPoint = amountPerPoint;
    }

    
}
