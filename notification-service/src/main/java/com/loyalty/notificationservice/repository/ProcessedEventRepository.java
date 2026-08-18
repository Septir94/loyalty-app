package com.loyalty.notificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loyalty.notificationservice.entity.ProcessedEvent;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent, String> {
    boolean existsByEventId(String eventId);

}
