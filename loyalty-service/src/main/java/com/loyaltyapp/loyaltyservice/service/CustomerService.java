package com.loyaltyapp.loyaltyservice.service;

import java.util.List;

import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterRequestDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterResponseDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerResponse;
import com.loyaltyapp.loyaltyservice.dto.CustomerStatusResponseDto;
import com.loyaltyapp.loyaltyservice.dto.TransactionHistoryResponse;

public interface CustomerService {
    public CustomerRegisterResponseDto registerCustomer(CustomerRegisterRequestDto requestDto);
    public CustomerStatusResponseDto inactivateCustomer(String phoneNumber); 
    public List<CustomerResponse> getAllCustomers(String ownerEmail);
    public List<TransactionHistoryResponse> getCustomerHistory(String ownerEmail, String phoneNumber);
}
