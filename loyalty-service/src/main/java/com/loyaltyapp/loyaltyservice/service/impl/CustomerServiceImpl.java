package com.loyaltyapp.loyaltyservice.service.impl;

import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterRequestDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterResponseDto;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.service.CustomerService;

public class CustomerServiceImpl implements CustomerService {

    @Override
    public CustomerRegisterResponseDto registerCustomer(CustomerRegisterRequestDto requestDto) {
        Customer customer = new Customer();
        return null;
    }

    @Override
    public void addPoints(String phoneNumber, int points) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addPoints'");
    }

    @Override
    public void redeemPoints(String phoneNumber, int points) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'redeemPoints'");
    }

    @Override
    public int getTotalPoints(String phoneNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTotalPoints'");
    }

    @Override
    public void inactivateCustomer(String phoneNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'inactivateCustomer'");
    }

}
