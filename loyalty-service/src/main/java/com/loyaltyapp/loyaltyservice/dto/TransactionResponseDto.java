package com.loyaltyapp.loyaltyservice.dto;

public class TransactionResponseDto {
    private int pointsEarned;
    private int totalPoints;

     public TransactionResponseDto(int pointsEarned, int totalPoints) {
        this.pointsEarned = pointsEarned;
        this.totalPoints = totalPoints;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
    
}
