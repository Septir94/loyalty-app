package com.loyaltyapp.loyaltyservice.dto;

public class CreateStoreResponse {
    private Long storeId;
    private String storeName;

    public CreateStoreResponse(Long storeId, String storeName) {
        this.storeId = storeId;
        this.storeName = storeName;
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

}
