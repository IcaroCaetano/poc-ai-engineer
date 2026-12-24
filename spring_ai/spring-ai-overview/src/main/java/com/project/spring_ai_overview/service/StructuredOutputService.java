package com.project.spring_ai_overview.service;

import com.project.spring_ai_overview.dto.TechnicalExplanation;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class StructuredOutputService {

    private final ChatClient chatClient;

    public StructuredOutputService(ChatClient.Builder builder) {

        this.chatClient = builder.build();
    }

    public TechnicalExplanation explain(String topic) {

        return chatClient.prompt()
                .system("""
                        You are a senior software engineer
                        specialized in Java and software architecture.

                        Provide accurate and practical technical explanations.

                        For the requested topic, provide:
                        - Concept
                        - Description
                        - Benefits
                        - Disadvantages
                        - Difficulty level

                        The difficulty level must be one of:
                        BEGINNER, INTERMEDIATE or ADVANCED.
                        """)
                .user("Explain the following technology: " + topic)
                .call()
                .entity(TechnicalExplanation.class);
    }
}