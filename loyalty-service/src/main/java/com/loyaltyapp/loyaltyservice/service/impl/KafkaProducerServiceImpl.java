package com.loyaltyapp.loyaltyservice.service.impl;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.loyaltyapp.loyaltyservice.dto.PointsAwardedEvent;
import com.loyaltyapp.loyaltyservice.service.KafkaProducerService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {
    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerServiceImpl.class);
    private static final String TOPIC = "loyalty.points.awarded.v1";
    private final KafkaTemplate<String, PointsAwardedEvent> kafkaTemplate;

    public KafkaProducerServiceImpl(KafkaTemplate<String, PointsAwardedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(PointsAwardedEvent event) {
        try {
            kafkaTemplate.send(TOPIC, event.customerId(), event);
            logger.info("Event sent: {}", event);
        } catch (Exception e) {
            logger.error("Error occurred while serializing event: {}", e.getMessage());
        }
    }
}
