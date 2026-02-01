package com.example.notification_consumer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest implements Serializable {
    private String requestId;
    private String userId;
    private String message;
    private String channel;
    private String destination;
}
