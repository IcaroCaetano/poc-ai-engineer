package com.project.spring_ai_overview.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PromptEngineeringService {

    private final ChatClient chatClient;

    public PromptEngineeringService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String simplePrompt(String message) {

        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public String systemPrompt(String message) {

        return chatClient.prompt()
                .system("""
                        You are a Senior Java Developer
                        specialized in Spring Boot.

                        Your responsibilities:
                        - Explain concepts clearly.
                        - Provide practical Java examples.
                        - Use technical language.
                        - Prefer clean code and good practices.
                        - Keep answers concise.
                        """)
                .user(message)
                .call()
                .content();
    }

    public String dynamicPrompt(String role, String message) {

        return chatClient.prompt()
                .system(s -> s.text("""
                    You are a {role}.

                    Explain the requested subject
                    according to your professional expertise.

                    Always provide practical examples.
                    """)
                        .param("role", role))
                .user(message)
                .call()
                .content();
    }
}