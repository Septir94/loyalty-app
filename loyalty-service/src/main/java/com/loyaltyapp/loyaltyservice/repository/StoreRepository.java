package com.loyaltyapp.loyaltyservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loyaltyapp.loyaltyservice.entity.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {
    Optional<Store> findByOwnerEmail(String ownerEmail);
    boolean existsByOwnerEmail(String ownerEmail);
}
