package com.example.notification_producer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RateLimiterService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    // CONFIG: Allow 10 requests per minute
    private static final int MAX_REQUESTS = 10;
    private static final int TIME_WINDOW = 60; // seconds

    public boolean isAllowed(String userId) {
        String key = "rate_limit:" + userId;

        // 1. Increment the counter for this user
        // increment() is "Atomic" - safe even with 100k concurrent threads
        Long count = redisTemplate.opsForValue().increment(key);

        // 2. If this is the first request, set the expiration timer
        if (count != null && count == 1) {
            redisTemplate.expire(key, TIME_WINDOW, TimeUnit.SECONDS);
        }

        // 3. Check if they exceeded the limit
        return count != null && count <= MAX_REQUESTS;
    }
}
