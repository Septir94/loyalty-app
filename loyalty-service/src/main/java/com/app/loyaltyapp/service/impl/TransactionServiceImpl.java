package com.app.loyaltyapp.service.impl;

import org.springframework.stereotype.Service;

import com.app.loyaltyapp.dto.TransactionRequestDto;
import com.app.loyaltyapp.dto.TransactionResponseDto;
import com.app.loyaltyapp.entity.Customer;
import com.app.loyaltyapp.entity.LoyaltyConfig;
import com.app.loyaltyapp.entity.PointTransaction;
import com.app.loyaltyapp.entity.Store;
import com.app.loyaltyapp.exception.StoreNotFoundException;
import com.app.loyaltyapp.repository.CustomerRepository;
import com.app.loyaltyapp.repository.PointTransactionRepository;
import com.app.loyaltyapp.repository.StoreRepository;
import com.app.loyaltyapp.service.RuleEngineService;
import com.app.loyaltyapp.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final PointTransactionRepository transactionRepository;
    private final RuleEngineService ruleEngineService;

    public TransactionServiceImpl(
            StoreRepository storeRepository,
            CustomerRepository customerRepository,
            PointTransactionRepository transactionRepository,
            RuleEngineService ruleEngineService) {
        this.storeRepository = storeRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
        this.ruleEngineService = ruleEngineService;
    }

    @Override
    public TransactionResponseDto processTransaction(String ownerEmail, TransactionRequestDto transactionRequestDto) {
         // 1. Cari toko berdasarkan pemilik (dari JWT)
        Store store = storeRepository.findByOwnerEmail(ownerEmail)
                .orElseThrow(() -> new StoreNotFoundException("Toko tidak ditemukan untuk akun ini"));

        LoyaltyConfig config = store.getLoyaltyConfig();

        // 2. Implicit registration: cari atau bikin customer baru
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
