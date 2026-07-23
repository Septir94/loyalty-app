package com.loyaltyapp.loyaltyservice.service;

import com.loyaltyapp.loyaltyservice.dto.TransactionRequestDto;
import com.loyaltyapp.loyaltyservice.dto.TransactionResponseDto;

public interface TransactionService {
    public TransactionResponseDto processTransaction(String ownerEmail, TransactionRequestDto transactionRequestDto);
}
