package com.example.notification_producer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest implements Serializable {

    // A unique ID to track the request (for idempotency)
    private String requestId;

    // The user who triggered the notification
    private String userId;

    // The message content (e.g., "Your OTP is 1234")
    private String message;

    // Channel: "SMS", "EMAIL", or "PUSH"
    private String channel;

    // The destination (email address or phone number)
    private String destination;
}