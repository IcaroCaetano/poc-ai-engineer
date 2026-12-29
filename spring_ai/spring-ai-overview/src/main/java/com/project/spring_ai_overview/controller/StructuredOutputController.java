package com.project.spring_ai_overview.controller;

import com.project.spring_ai_overview.dto.TechnicalExplanation;
import com.project.spring_ai_overview.service.StructuredOutputService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/structured")
public class StructuredOutputController {

    private final StructuredOutputService service;

    public StructuredOutputController(
            StructuredOutputService service) {
        this.service = service;
    }

    @GetMapping("/explain")
    public TechnicalExplanation explain(
            @RequestParam String topic) {

        return service.explain(topic);
    }


    @GetMapping("/explain/spec")
    public TechnicalExplanation explainWithSpec(
            @RequestParam String topic) {

        return service.explain(topic);
    }
}