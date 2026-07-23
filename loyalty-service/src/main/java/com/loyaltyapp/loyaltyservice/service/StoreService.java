package com.loyaltyapp.loyaltyservice.service;

public interface StoreService {
    public void registerStore(String storeName, String storeLocation);
    public void updateStoreDetails(String storeName, String newStoreLocation);

}
