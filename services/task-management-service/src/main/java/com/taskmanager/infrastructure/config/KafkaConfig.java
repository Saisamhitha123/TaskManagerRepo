package com.taskmanager.infrastructure.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic taskCreatedTopic() {
        return new NewTopic("task-created-topic", 3, (short) 1);
        // 3 partitions
        // replication factor = 1
    }
}