package com.loyaltyapp.loyaltyservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerRegisterRequestDto {
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9+\\-() ]{4,15}$", message = "Phone number format is invalid")
    private String phoneNumber;

    @NotBlank(message = "Customer name is required")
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
