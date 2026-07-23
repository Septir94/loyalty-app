package com.loyaltyapp.loyaltyservice.dto;

public class CustomerRegisterResponseDto {
    private String phoneNumber;
    private String name;
    private int totalPoints;

    public CustomerRegisterResponseDto(String phoneNumber, String name, int totalPoints) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.totalPoints = totalPoints;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
}
