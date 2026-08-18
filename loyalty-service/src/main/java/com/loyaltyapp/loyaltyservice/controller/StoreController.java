package com.loyaltyapp.loyaltyservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loyaltyapp.loyaltyservice.dto.CreateStoreRequest;
import com.loyaltyapp.loyaltyservice.dto.CreateStoreResponse;
import com.loyaltyapp.loyaltyservice.dto.StoreResponseDto;
import com.loyaltyapp.loyaltyservice.service.StoreService;
import com.loyaltyapp.loyaltyservice.util.SecurityUtils;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequestMapping("/api/loyalty/v1")
public class StoreController {
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @PreAuthorize("hasAuthority('ROLE_STORE_ADMIN')")
    @GetMapping("/stores")
    public List<StoreResponseDto> getAllStores() {
        return storeService.getAllStores();
    }
    
    @PreAuthorize("hasAuthority('ROLE_STORE_ADMIN')")
    @PostMapping("/stores")
    public ResponseEntity<CreateStoreResponse> createStore(@Valid @RequestBody CreateStoreRequest request) {
        String ownerEmail = SecurityUtils.getCurrentUserEmail();
        CreateStoreResponse response = storeService.createStore(ownerEmail, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
