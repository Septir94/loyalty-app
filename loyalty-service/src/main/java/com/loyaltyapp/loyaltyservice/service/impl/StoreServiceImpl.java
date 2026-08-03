package com.loyaltyapp.loyaltyservice.service.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.dto.CreateStoreRequest;
import com.loyaltyapp.loyaltyservice.dto.CreateStoreResponse;
import com.loyaltyapp.loyaltyservice.dto.StoreResponseDto;
import com.loyaltyapp.loyaltyservice.entity.LoyaltyConfig;
import com.loyaltyapp.loyaltyservice.entity.Store;
import com.loyaltyapp.loyaltyservice.exception.DuplicateStoreException;
import com.loyaltyapp.loyaltyservice.repository.StoreRepository;
import com.loyaltyapp.loyaltyservice.service.StoreService;
import com.loyaltyapp.loyaltyservice.util.MessageResolver;

@Service
public class StoreServiceImpl implements StoreService {
    private final StoreRepository storeRepository;
    private final MessageResolver messageResolver;

    public StoreServiceImpl(StoreRepository storeRepository, MessageResolver messageResolver) {
        this.storeRepository = storeRepository;
        this.messageResolver = messageResolver;
    }

    @Override
    public CreateStoreResponse createStore(String ownerEmail, CreateStoreRequest request) {
        if (storeRepository.existsByOwnerEmail(ownerEmail)) {
            throw new DuplicateStoreException(messageResolver.get("errors.store.duplicate"));
        }

        Store store = new Store();
        store.setName(request.getName());
        store.setOwnerEmail(ownerEmail);

        LoyaltyConfig config = new LoyaltyConfig(store);
        config.setAmountPerPoint(request.getAmountPerPoint());
        store.setLoyaltyConfig(config); // pastikan ada helper/setter buat relasi OneToOne ini juga

        Store savedStore = storeRepository.save(store); // cascade juga akan save LoyaltyConfig kalau di-setup dengan
                                                        // benar

        return new CreateStoreResponse(savedStore.getId(), savedStore.getName());
    }

    @Override
    public List<StoreResponseDto> getAllStores() {
        List<Store> stores = storeRepository.findAll();
        return stores.stream().map(a -> new StoreResponseDto(a.getId(), a.getName())).toList();
    }

    @Override
    public StoreResponseDto getStoreByOwner() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStoreByOwner'");
    }

}
