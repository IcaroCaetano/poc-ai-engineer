package com.project.spring_ai_overview.dto;

import java.util.List;

public record TechnicalExplanation(
        String concept,
        String description,
        List<String> benefits,
        List<String> disadvantages,
        String difficultyLevel
) {}