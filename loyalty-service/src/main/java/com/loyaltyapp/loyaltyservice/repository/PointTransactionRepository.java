package com.loyaltyapp.loyaltyservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loyaltyapp.loyaltyservice.entity.PointTransaction;

public interface PointTransactionRepository extends JpaRepository<PointTransaction, Long> {

}
