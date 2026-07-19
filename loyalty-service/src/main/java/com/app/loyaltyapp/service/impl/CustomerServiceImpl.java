package com.app.loyaltyapp.service.impl;

import com.app.loyaltyapp.dto.CustomerRegisterRequestDto;
import com.app.loyaltyapp.dto.CustomerRegisterResponseDto;
import com.app.loyaltyapp.entity.Customer;
import com.app.loyaltyapp.service.CustomerService;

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
