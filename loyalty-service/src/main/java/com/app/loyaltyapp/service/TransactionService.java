package com.app.loyaltyapp.service;

import com.app.loyaltyapp.dto.TransactionRequestDto;
import com.app.loyaltyapp.dto.TransactionResponseDto;

public interface TransactionService {
    public TransactionResponseDto processTransaction(String ownerEmail, TransactionRequestDto transactionRequestDto);
}
