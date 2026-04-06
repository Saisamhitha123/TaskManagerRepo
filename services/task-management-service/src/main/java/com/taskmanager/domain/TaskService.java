package com.taskmanager.domain;


import com.taskmanager.infrastructure.persistence.TaskRepo;
import jakarta.transaction.Transactional;
import org.apache.kafka.common.IsolationLevel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static org.apache.kafka.common.IsolationLevel.READ_COMMITTED;

@Service
public class TaskService {

    @Autowired
    TaskRepo taskRepo;

    @Autowired
    KafkaTemplate kafkaTemplate;



    @Transactional(IsolationLevel.READ_COMMITTED)

    public Task createTask(Task t)


    {

        taskRepo.sa
        kafkaTemplate.send("task-created", new TaskCreatedEvent(task.getId()));

    }

    @KafkaListener(topics = "notification-failed")
    public void handleFailure(Task event) {

        Task task = taskRepo.fi(event.getTaskId()).orElseThrow();

        task.setStatus("CANCELLED");
        taskRepository.save(task);
    }

    @KafkaListener(topics = "notification-success")
    public void handleSuccess(TaskCreatedEvent event) {

        Task task = taskRepository.findById(event.getTaskId()).orElseThrow();

        task.setStatus("COMPLETED");
        taskRepository.save(task);
    }

    @CacheEvict(value = "recentTasks", key = "#task.userId")

    public Task updateTask(Long id, String newStatus) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(newStatus);

        return taskRepo.save(task); // 🔥 version check happens here
    }


    @Cacheable(value = "recentTasks", key = "#userId", unless = "#result == null",sync=true)
    public List<Task> getRecentTasks(Long userId) {
        return taskRepo.findTop20ByUserIdOrderByCreatedAtDesc(userId);
    }

    @Configuration
    public class AsyncConfig {

        @Bean(name = "taskExecutor")
        public Executor taskExecutor() {

            ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

            executor.setCorePoolSize(5);     // always running threads
            executor.setMaxPoolSize(10);     // max threads
            executor.setQueueCapacity(50);   // queue size
            executor.setThreadNamePrefix("Task-");

            executor.initialize();
            return executor;
        }
    }
}
