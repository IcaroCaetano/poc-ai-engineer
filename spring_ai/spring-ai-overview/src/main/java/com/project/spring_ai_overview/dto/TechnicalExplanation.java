package com.project.spring_ai_overview.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record TechnicalExplanation(
        @JsonProperty(value = "concept", required = true)
        String concept,

        @JsonProperty(value = "description", required = true)
        String description,

        @JsonProperty(value = "benefits", required = true)
        List<String> benefits,

        @JsonProperty(value = "disadvantages", required = true)
        List<String> disadvantages,

        @JsonProperty(value = "difficultyLevel", required = true)
        String difficultyLevel
) {}