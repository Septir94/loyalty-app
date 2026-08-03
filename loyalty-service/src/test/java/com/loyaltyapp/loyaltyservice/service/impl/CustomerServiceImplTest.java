package com.loyaltyapp.loyaltyservice.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterRequestDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterResponseDto;
import com.loyaltyapp.loyaltyservice.entity.Customer;
import com.loyaltyapp.loyaltyservice.entity.Store;
import com.loyaltyapp.loyaltyservice.repository.CustomerRepository;
import com.loyaltyapp.loyaltyservice.repository.PointTransactionRepository;
import com.loyaltyapp.loyaltyservice.repository.StoreRepository;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private StoreRepository storeRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private PointTransactionRepository transactionRepository;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void registerCustomer_shouldSaveCustomerForCurrentStoreOwner() {
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "owner@mail.com",
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_STORE_ADMIN"))));

        Store store = new Store("My Store", "owner@mail.com");
        store.setId(10L);

        when(storeRepository.findByOwnerEmail("owner@mail.com")).thenReturn(Optional.of(store));
        when(customerRepository.findByPhoneNumberAndStoreId("0812345678", 10L)).thenReturn(Optional.empty());
        when(customerRepository.save(any(Customer.class))).thenAnswer(invocation -> {
            Customer customer = invocation.getArgument(0);
            customer.setId(77L);
            return customer;
        });

        CustomerRegisterRequestDto request = new CustomerRegisterRequestDto("0812345678", "Budi");
        CustomerRegisterResponseDto response = customerService.registerCustomer(request);

        assertNotNull(response);
        assertEquals("0812345678", response.getPhoneNumber());
        assertEquals("Budi", response.getName());
        assertEquals(0, response.getTotalPoints());
    }
}
