package com.loyaltyapp.loyaltyservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterRequestDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterResponseDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerResponse;
import com.loyaltyapp.loyaltyservice.dto.CustomerStatusResponseDto;
import com.loyaltyapp.loyaltyservice.dto.TransactionHistoryResponse;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.entity.Store;
import com.loyaltyapp.loyaltyservice.exception.CustomerNotFoundException;
import com.loyaltyapp.loyaltyservice.exception.StoreNotFoundException;
import com.loyaltyapp.loyaltyservice.repository.CustomerRepository;
import com.loyaltyapp.loyaltyservice.repository.PointTransactionRepository;
import com.loyaltyapp.loyaltyservice.repository.StoreRepository;
import com.loyaltyapp.loyaltyservice.service.CustomerService;
import com.loyaltyapp.loyaltyservice.util.MessageResolver;
import com.loyaltyapp.loyaltyservice.util.SecurityUtils;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final PointTransactionRepository transactionRepository;
    private final MessageResolver messageResolver;

    public CustomerServiceImpl(StoreRepository storeRepository, CustomerRepository customerRepository,
            PointTransactionRepository transactionRepository, MessageResolver messageResolver) {
        this.storeRepository = storeRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
        this.messageResolver = messageResolver;
    }

    @Override
    public CustomerRegisterResponseDto registerCustomer(CustomerRegisterRequestDto requestDto) {
        String ownerEmail = SecurityUtils.getCurrentUserEmail();
        Store store = storeRepository.findByOwnerEmail(ownerEmail)
                .orElseThrow(() -> new StoreNotFoundException(messageResolver.get("errors.store.not.found")));

        String phoneNumber = requestDto.getPhoneNumber().trim();
        String name = requestDto.getName().trim();

        customerRepository.findByPhoneNumberAndStoreId(phoneNumber, store.getId())
                .ifPresent(existingCustomer -> {
                    throw new IllegalArgumentException(messageResolver.get("errors.customer.phone.exists"));
                });

        Customer customer = new Customer();
        customer.setPhoneNumber(phoneNumber);
        customer.setName(name);
        customer.setStore(store);
        customer.setTotalPoints(0);
        customer.setActive(true);

        Customer savedCustomer = customerRepository.save(customer);
        return new CustomerRegisterResponseDto(savedCustomer.getPhoneNumber(), savedCustomer.getName(), savedCustomer.getTotalPoints());
    }

    @Override
    public CustomerStatusResponseDto inactivateCustomer(String phoneNumber) {
        String ownerEmail = SecurityUtils.getCurrentUserEmail();
        Store store = storeRepository.findByOwnerEmail(ownerEmail)
                .orElseThrow(() -> new StoreNotFoundException(messageResolver.get("errors.store.not.found")));

        Customer customer = customerRepository.findByPhoneNumberAndStoreId(phoneNumber, store.getId())
                .orElseThrow(() -> new CustomerNotFoundException(messageResolver.get("errors.customer.not.found")));

        customer.setActive(false);
        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerStatusResponseDto(savedCustomer.getPhoneNumber(), savedCustomer.getName(), savedCustomer.isActive());
    }

    @Override
    public List<CustomerResponse> getAllCustomers(String ownerEmail) {
        Store store = storeRepository.findByOwnerEmail(ownerEmail)
                .orElseThrow(() -> new StoreNotFoundException(messageResolver.get("errors.store.not.found")));

        return customerRepository.findByStoreId(store.getId()).stream()
                .map(c -> new CustomerResponse(c.getId(), c.getPhoneNumber(), c.getTotalPoints()))
                .toList();
    }

    @Override
    public List<TransactionHistoryResponse> getCustomerHistory(String ownerEmail, String phoneNumber) {
        Store store = storeRepository.findByOwnerEmail(ownerEmail)
                .orElseThrow(() -> new StoreNotFoundException(messageResolver.get("errors.store.not.found")));

        Customer customer = customerRepository.findByPhoneNumberAndStoreId(phoneNumber, store.getId())
                .orElseThrow(() -> new CustomerNotFoundException(messageResolver.get("errors.customer.not.found")));

        return transactionRepository.findByCustomerIdOrderByCreatedAtDesc(customer.getId()).stream()
                .map(t -> new TransactionHistoryResponse(t.getId(), t.getTransactionAmount(), t.getPointsEarned(), t.getCreatedAt()))
                .toList();
    }

}
