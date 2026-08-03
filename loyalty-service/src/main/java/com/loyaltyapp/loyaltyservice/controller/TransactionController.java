package com.loyaltyapp.loyaltyservice.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loyaltyapp.loyaltyservice.dto.TransactionRequestDto;
import com.loyaltyapp.loyaltyservice.dto.TransactionResponseDto;
import com.loyaltyapp.loyaltyservice.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loyalty/v1")
public class TransactionController {
private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transaction")
    public TransactionResponseDto transaction(@Valid @RequestBody TransactionRequestDto request) {
        String ownerEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        return transactionService.processTransaction(ownerEmail, request);
    }
}
