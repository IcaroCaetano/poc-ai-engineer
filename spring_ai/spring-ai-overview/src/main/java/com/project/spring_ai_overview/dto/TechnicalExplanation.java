package com.project.spring_ai_overview.dto;

import com.project.spring_ai_overview.enums.DifficultyLevel;

import java.util.List;

public record TechnicalExplanation(
        String concept,
        String description,
        List<String> benefits,
        List<String> disadvantages,
        DifficultyLevel difficultyLevel
) {}