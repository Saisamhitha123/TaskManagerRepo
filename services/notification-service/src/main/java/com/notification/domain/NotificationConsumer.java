package com.notification.domain;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(topics = "task-created-topic", groupId = "notification-group")
    public void consume(Task event) {

        System.out.println("Received event: ");
    }
}
