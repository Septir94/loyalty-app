package com.loyaltyapp.loyaltyservice.dto;

public class CustomerResponse {
    private Long customerId;
    private String phoneNumber;
    private Integer totalPoints;

    public CustomerResponse(Long customerId, String phoneNumber, Integer totalPoints) {
        this.customerId = customerId;
        this.phoneNumber = phoneNumber;
        this.totalPoints = totalPoints;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Integer getTotalPoints() {
        return totalPoints;
    }
}
