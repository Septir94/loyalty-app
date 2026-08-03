package com.loyaltyapp.loyaltyservice.dto;

import java.time.LocalDateTime;

public class TransactionHistoryResponse {
    private Long transactionId;
    private Long transactionAmount;
    private Integer pointsEarned;
    private LocalDateTime createdAt;

    public TransactionHistoryResponse(Long transactionId, Long transactionAmount, Integer pointsEarned,
            LocalDateTime createdAt) {
        this.transactionId = transactionId;
        this.transactionAmount = transactionAmount;
        this.pointsEarned = pointsEarned;
        this.createdAt = createdAt;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Long getTransactionAmount() {
        return transactionAmount;
    }

    public Integer getPointsEarned() {
        return pointsEarned;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
