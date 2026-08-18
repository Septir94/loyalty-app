package com.loyaltyapp.loyaltyservice.service;

import com.loyaltyapp.loyaltyservice.dto.PointsAwardedEvent;

public interface KafkaProducerService {
    public void sendEvent(PointsAwardedEvent event);
}
