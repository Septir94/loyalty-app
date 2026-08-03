package com.loyaltyapp.loyaltyservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loyaltyapp.loyaltyservice.entity.PointTransaction;

public interface PointTransactionRepository extends JpaRepository<PointTransaction, Long> {
    List<PointTransaction> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
}
