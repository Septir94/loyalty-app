package com.loyaltyapp.loyaltyservice.dto;

public class CustomerStatusResponseDto {
    private String phoneNumber;
    private String name;
    private boolean active;

    public CustomerStatusResponseDto(String phoneNumber, String name, boolean active) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.active = active;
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
