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

    /**
     * Saida:
     * {
     *   "concept": "Lightweight threads in Java 9+",
     *   "description": "Java Virtual Threads (JVT) are a feature introduced in Java 9 that allows the JVM to create multiple lightweight threads in a single native OS thread, providing higher concurrency and better performance. JVTs are particularly useful in multi-threaded applications where traditional threads can consume significant resources.",
     *   "benefits": [
     *     "Improved performance",
     *     "Better debugging",
     *     "Enhanced scalability"
     *   ],
     *   "disadvantages": [
     *     "Understanding of JVM internals is required",
     *     "May not be compatible with all existing libraries"
     *   ],
     *   "difficultyLevel": "INTERMEDIATE"
     * }
     */

    public TechnicalExplanation explainWithSpec(String topic) {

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
                .entity(TechnicalExplanation.class, ChatClient.EntityParamSpec::useProviderStructuredOutput);

        /**
         * {
         *   "concept": "Java Virtual Threads",
         *   "description": "Java Virtual Threads (JVT) are a feature introduced in Java 11 that allow for concurrent tasks to run using a different thread stack, providing improved efficiency and reduced stack pressure.",
         *   "benefits": [
         *     "Improved concurrency",
         *     "Reduced stack pressure",
         *     "Higher scalability"
         *   ],
         *   "disadvantages": [
         *     "Complexity increase",
         *     "Potential performance overhead"
         *   ],
         *   "difficultyLevel": "INTERMEDIATE"
         * }
         */
    }
}