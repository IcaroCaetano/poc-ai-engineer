package com.project.spring_ai_overview.service;

import com.project.spring_ai_overview.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

@Service
public class SessionService {

    private final ChatClient chatClient;
    private final org.springframework.ai.session.SessionService sessionService;

    public SessionService(
            ChatClient sessionChatClient,
            org.springframework.ai.session.SessionService sessionService) {

        this.chatClient = sessionChatClient;
        this.sessionService = sessionService;
    }

    public ChatResponse chat(String sessionId, String message) {

        String response = chatClient.prompt()
                .system("""
                        You are a helpful Java software engineer.
                        Answer clearly and provide practical examples.
                        """)
                .user(message)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();

        return new ChatResponse(sessionId, response);
    }

    public void deleteSession(String sessionId) {
        sessionService.delete(sessionId);
    }
}