package com.taskmanager.infrastructure.config;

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