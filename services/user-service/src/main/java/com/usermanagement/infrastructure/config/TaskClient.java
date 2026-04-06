package com.usermanagement.infrastructure.config;

import org.springframework.retry.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TaskClient {

    private final RestTemplate restTemplate;

    public TaskClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "taskService", fallbackMethod = "fallbackCreateTask")
    public String createTask(String request) {

        return restTemplate.postForObject(
                "http://localhost:8082/tasks",
                request,
                String.class
        );
    }

    // IMPORTANT: fallback must match parameters + Throwable
    public String fallbackCreateTask(String request, Throwable ex) {

        System.out.println("Error: " + ex.getMessage());

        return "Task Service is currently unavailable. Please try later.";
    }
}