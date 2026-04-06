package com.taskmanager.domain;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TaskProducer {

    @Autowired
    private KafkaTemplate<String, Task> kafkaTemplate;

    public void publishTaskEvent(Task task) {

        Task event = new Task();
        kafkaTemplate.send("task-created-topic", event);
    }


}
