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
                        You are a senior Java software engineer.

                        Return a structured technical explanation.

                        Provide meaningful values for every field.
                        Do not return null values.

                        Explain the topic accurately.
                        """)
                .user("Explain the following technology: " + topic)
                .call()
                .entity(TechnicalExplanation.class);
    }
}