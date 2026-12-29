package com.project.spring_ai_overview.controller;

import com.project.spring_ai_overview.dto.ChatRequest;
import com.project.spring_ai_overview.dto.ChatResponse;
import com.project.spring_ai_overview.service.SessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {


        this.sessionService = sessionService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        return sessionService.chat(
                request.sessionId(),
                request.message()
        );
    }

    @DeleteMapping("/{sessionId}")
    public void deleteSession(@PathVariable String sessionId) {

        sessionService.deleteSession(sessionId);
    }
}