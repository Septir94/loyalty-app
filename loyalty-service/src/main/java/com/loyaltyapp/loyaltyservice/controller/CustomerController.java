package com.loyaltyapp.loyaltyservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterRequestDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerRegisterResponseDto;
import com.loyaltyapp.loyaltyservice.dto.CustomerResponse;
import com.loyaltyapp.loyaltyservice.dto.CustomerStatusResponseDto;
import com.loyaltyapp.loyaltyservice.dto.TransactionHistoryResponse;
import com.loyaltyapp.loyaltyservice.service.CustomerService;
import com.loyaltyapp.loyaltyservice.util.SecurityUtils;

import jakarta.validation.Valid;

@RestController
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequestMapping("/api/loyalty/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PreAuthorize("hasAuthority('ROLE_STORE_ADMIN')")
    @PostMapping
    public ResponseEntity<CustomerRegisterResponseDto> registerCustomer(@Valid @RequestBody CustomerRegisterRequestDto requestDto) {
        CustomerRegisterResponseDto response = customerService.registerCustomer(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAuthority('ROLE_STORE_ADMIN')")
    @PostMapping("/{phoneNumber}/inactivate")
    public ResponseEntity<CustomerStatusResponseDto> inactivateCustomer(@PathVariable String phoneNumber) {
        CustomerStatusResponseDto response = customerService.inactivateCustomer(phoneNumber);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        String ownerEmail = SecurityUtils.getCurrentUserEmail();
        return customerService.getAllCustomers(ownerEmail);
    }

    @GetMapping("/{phoneNumber}/history")
    public List<TransactionHistoryResponse> getCustomerHistory(@PathVariable String phoneNumber) {
        String ownerEmail = SecurityUtils.getCurrentUserEmail();
        return customerService.getCustomerHistory(ownerEmail, phoneNumber);
    }
}
