package com.project.spring_ai_overview.dto;

public record ChatRequest(
        String sessionId,
        String message
) {}