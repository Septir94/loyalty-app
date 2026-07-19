package com.app.loyaltyapp.service;

import com.app.loyaltyapp.dto.CustomerRegisterRequestDto;
import com.app.loyaltyapp.dto.CustomerRegisterResponseDto;

public interface CustomerService {
    public CustomerRegisterResponseDto registerCustomer(CustomerRegisterRequestDto requestDto);
    public void addPoints(String phoneNumber, int points);
    public void redeemPoints(String phoneNumber, int points);
    public int getTotalPoints(String phoneNumber);
    public void inactivateCustomer(String phoneNumber); 
}
