package com.app.loyaltyapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.loyaltyapp.entity.PointTransaction;

public interface PointTransactionRepository extends JpaRepository<PointTransaction, Long> {

}
