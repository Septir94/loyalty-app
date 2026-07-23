package com.loyaltyapp.loyaltyservice.service;

import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterRequestDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterResponseDto;

public interface CustomerService {
    public CustomerRegisterResponseDto registerCustomer(CustomerRegisterRequestDto requestDto);
    public void addPoints(String phoneNumber, int points);
    public void redeemPoints(String phoneNumber, int points);
    public int getTotalPoints(String phoneNumber);
    public void inactivateCustomer(String phoneNumber); 
}
