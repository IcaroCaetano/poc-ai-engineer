package com.project.spring_ai_overview.controller;

import com.project.spring_ai_overview.dto.ChatRequest;
import com.project.spring_ai_overview.dto.ChatResponse;
import com.project.spring_ai_overview.service.SessionChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    private final SessionChatService sessionChatService;

    public SessionController(SessionChatService sessionChatService) {


        this.sessionChatService = sessionChatService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        return sessionChatService.chat(
                request.sessionId(),
                request.message()
        );
    }

    @DeleteMapping("/{sessionId}")
    public void deleteSession(@PathVariable String sessionId) {

        sessionChatService.deleteSession(sessionId);
    }
}