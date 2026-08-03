package com.loyaltyapp.loyaltyservice.service.impl;

import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.dto.TransactionRequestDto;
import com.loyaltyapp.loyaltyservice.dto.TransactionResponseDto;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyConfig;
import com.loyaltyapp.loyaltyservice.entity.PointTransaction;
import com.loyaltyapp.loyaltyservice.entity.Store;
import com.loyaltyapp.loyaltyservice.exception.StoreNotFoundException;
import com.loyaltyapp.loyaltyservice.repository.CustomerRepository;
import com.loyaltyapp.loyaltyservice.repository.PointTransactionRepository;
import com.loyaltyapp.loyaltyservice.repository.StoreRepository;
import com.loyaltyapp.loyaltyservice.service.RuleEngineService;
import com.loyaltyapp.loyaltyservice.service.TransactionService;
import com.loyaltyapp.loyaltyservice.util.MessageResolver;

@Service
public class TransactionServiceImpl implements TransactionService {
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final PointTransactionRepository transactionRepository;
    private final RuleEngineService ruleEngineService;
    private final MessageResolver messageResolver;

    public TransactionServiceImpl(
            StoreRepository storeRepository,
            CustomerRepository customerRepository,
            PointTransactionRepository transactionRepository,
            RuleEngineService ruleEngineService, MessageResolver messageResolver) {
        this.storeRepository = storeRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
        this.ruleEngineService = ruleEngineService;
        this.messageResolver = messageResolver;
    }

    @Override
    public TransactionResponseDto processTransaction(String ownerEmail, TransactionRequestDto transactionRequestDto) {
         // 1. Find the store based on the owner (from JWT)
        Store store = storeRepository.findByOwnerEmail(ownerEmail)
                .orElseThrow(() -> new StoreNotFoundException(messageResolver.get("errors.store.not.found")));

        LoyaltyConfig config = store.getLoyaltyConfig();

        // 2. Implicit registration: find or create a new customer
        Customer customer = customerRepository
                .findByPhoneNumberAndStoreId(transactionRequestDto.getPhoneNumber(), store.getId())
                .orElseGet(() -> {
                    Customer newCustomer = new Customer();
                    newCustomer.setPhoneNumber(transactionRequestDto.getPhoneNumber());
                    newCustomer.setStore(store);
                    newCustomer.setTotalPoints(0);
                    return customerRepository.save(newCustomer);
                });

        ruleEngineService.validateTransaction(config, transactionRequestDto.getAmount(), customer);

        int rawPoints = (int) (transactionRequestDto.getAmount() / config.getAmountPerPoint());

        int finalPoints = ruleEngineService.adjustPoints(config, rawPoints, customer);

        customer.setTotalPoints(customer.getTotalPoints() + finalPoints);
        customerRepository.save(customer);

        PointTransaction transaction = new PointTransaction();
        transaction.setCustomer(customer);
        transaction.setTransactionAmount(transactionRequestDto.getAmount());
        transaction.setPointsEarned(finalPoints);
        transactionRepository.save(transaction);

        return new TransactionResponseDto(finalPoints, customer.getTotalPoints());
    }

}
