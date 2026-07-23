package com.loyaltyapp.loyaltyservice.dto;

public class CustomerRegisterRequestDto {
    private String phoneNumber;
    private String name;

    // Constructors
    public CustomerRegisterRequestDto() {
    }

    public CustomerRegisterRequestDto(String phoneNumber, String name) {
        this.phoneNumber = phoneNumber;
        this.name = name;
    }

    // Getters and Setters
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
}
