package com.loyalty.notificationservice.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.loyalty.notificationservice.dto.PointsAwardedEvent;
import com.loyalty.notificationservice.entity.ProcessedEvent;
import com.loyalty.notificationservice.repository.ProcessedEventRepository;

import jakarta.transaction.Transactional;

@Component
public class PointsAwardedListener {
    private static final Logger logger = LoggerFactory.getLogger(PointsAwardedListener.class);
    private final ProcessedEventRepository processedEventRepository;

    public PointsAwardedListener(ProcessedEventRepository processedEventRepository) {
        this.processedEventRepository = processedEventRepository;
    }

    @KafkaListener(topics = "loyalty.points.awarded.v1", groupId = "notification-service")
    @Transactional(rollbackOn = Exception.class)
    public void handle(PointsAwardedEvent event) {
            boolean isDuplicate = processedEventRepository.existsById(event.eventId());
            if (!isDuplicate) {
                logger.info("Sending push notification for event: {}", event.eventId());
                processedEventRepository.save(new ProcessedEvent(event.eventId(), event.occurredAt()));
            } else {
                logger.info("Skip duplicate event: {}", event.eventId());
            }
    }

    
}
