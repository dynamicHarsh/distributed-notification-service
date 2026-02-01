package com.example.notification_producer.controller;



import com.example.notification_producer.dto.NotificationRequest;
import com.example.notification_producer.service.RateLimiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final RateLimiterService rateLimiterService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {

        // 1. Validation (Basic check)
        if (request.getUserId() == null || request.getDestination() == null) {
            return ResponseEntity.badRequest().body("Missing userId or destination");
        }

        // 2. Rate Limiting Check (The Guardrail)
        if (!rateLimiterService.isAllowed(request.getUserId())) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate limit exceeded. Try again in a minute.");
        }

        // 3. Enrich the request (Add an ID if missing)
        request.setRequestId(UUID.randomUUID().toString());

        // 4. Send to Kafka (The "Fire and Forget")
        // Topic: "notification.send"
        kafkaTemplate.send("notification.send", request);

        // 5. Return success immediately
        return ResponseEntity.accepted().body("Request accepted. ID: " + request.getRequestId());
    }
}