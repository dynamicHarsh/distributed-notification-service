package com.example.notification_consumer.service;

import com.example.notification_consumer.dto.NotificationRequest;
import com.example.notification_consumer.entity.NotificationLog;
import com.example.notification_consumer.repository.NotificationLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor // <--- This is CRITICAL. It creates the constructor for the repository.
public class NotificationConsumer {

    private final NotificationLogRepository repository; // <--- The connection to MongoDB

    @KafkaListener(topics = "notification.send", groupId = "notification-group-v3") // Ensure group ID matches your config
    public void consume(NotificationRequest request) {

        log.info("Received request: {}", request.getRequestId());

        // 1. Prepare the Log Entry
        NotificationLog logEntry = new NotificationLog();
        logEntry.setRequestId(request.getRequestId());
        logEntry.setUserId(request.getUserId());
        logEntry.setChannel(request.getChannel());
        logEntry.setDestination(request.getDestination());
        logEntry.setTimestamp(LocalDateTime.now());

        try {
            // 2. Simulate processing (Email sending)
            Thread.sleep(100);

            // Success
            logEntry.setStatus("SENT");
            log.info("Notification sent to {} via {}", request.getDestination(), request.getChannel());

        } catch (Exception e) {
            // Failure
            logEntry.setStatus("FAILED");
            logEntry.setErrorMessage(e.getMessage());
            log.error("Failed to send notification", e);
        } finally {
            // 3. ALWAYS save to MongoDB
            repository.save(logEntry);
            log.info("Log saved to MongoDB: {}", logEntry.getId());
        }
    }
}