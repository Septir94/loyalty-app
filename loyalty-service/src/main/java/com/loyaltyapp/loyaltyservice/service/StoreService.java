package com.loyaltyapp.loyaltyservice.service;

import java.util.List;

import com.loyaltyapp.loyaltyservice.dto.CreateStoreRequest;
import com.loyaltyapp.loyaltyservice.dto.CreateStoreResponse;
import com.loyaltyapp.loyaltyservice.dto.StoreResponseDto;

public interface StoreService {
    CreateStoreResponse createStore(String ownerEmail, CreateStoreRequest request);
    List<StoreResponseDto> getAllStores();
    StoreResponseDto getStoreByOwner();

}
