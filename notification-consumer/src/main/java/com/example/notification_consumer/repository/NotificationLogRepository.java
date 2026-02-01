package com.example.notification_consumer.repository;

import com.example.notification_consumer.entity.NotificationLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationLogRepository extends MongoRepository<NotificationLog, String> {
    // This gives us .save(), .findById(), etc. for free!
}