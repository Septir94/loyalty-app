package com.loyaltyapp.loyaltyservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loyaltyapp.loyaltyservice.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByPhoneNumberAndStoreId(String phoneNumber, Long storeId);
    List<Customer> findByStoreId(Long storeId);
}
