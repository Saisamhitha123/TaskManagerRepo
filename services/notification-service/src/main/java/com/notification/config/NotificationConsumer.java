package com.notification.config;

@Service
public class NotificationConsumer {

    private final NotificationWebSocketHandler handler;

    public NotificationConsumer(NotificationWebSocketHandler handler) {
        this.handler = handler;
    }

    @KafkaListener(topics = "task-notifications", groupId = "notification-group")
    public void consume(String message) {

        System.out.println("Received from Kafka: " + message);

        // message format: userId:taskName
        String[] parts = message.split(":");
        String userId = parts[0];
        String taskName = parts[1];

        handler.sendToUser(userId, "Task Assigned: " + taskName);
    }
}