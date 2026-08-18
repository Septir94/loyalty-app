package com.loyaltyapp.loyaltyservice.dto;

import java.time.Instant;

public record PointsAwardedEvent(
        String eventId,
        String tenantId,
        String customerId,
        String ruleId,
        int pointsAwarded,
        Instant occurredAt) {
}
