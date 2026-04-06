package com.taskmanager.infrastructure.config;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateTaskDescription(String taskTitle, String context) {

        return chatClient.prompt()

                // System Prompt (behavior of AI)
                .system("""
                        You are a helpful software project assistant.
                        Generate clear and concise task descriptions.
                        Use professional language and include technical details if needed.
                        """)

                // Context provided to AI
                .user("""
                        Context: %s
                        
                        Task Title: %s
                        
                        Generate a detailed task description.
                        """.formatted(context, taskTitle))

                .call()
                .content();
    }
}