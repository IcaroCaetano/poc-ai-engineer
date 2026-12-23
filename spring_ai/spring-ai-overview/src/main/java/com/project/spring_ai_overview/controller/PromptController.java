package com.project.spring_ai_overview.controller;

import com.project.spring_ai_overview.dto.PromptRequest;
import com.project.spring_ai_overview.dto.PromptResponse;
import com.project.spring_ai_overview.service.PromptEngineeringService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prompts")
public class PromptController {

    private final PromptEngineeringService service;

    public PromptController(PromptEngineeringService service) {
        this.service = service;
    }

    @PostMapping("/simple")
    public PromptResponse simple(@RequestBody PromptRequest request) {

        String response = service.simplePrompt(request.message());

        return new PromptResponse("SIMPLE", response);
    }

    @PostMapping("/system")
    public PromptResponse system(@RequestBody PromptRequest request) {

        String response = service.systemPrompt(request.message());

        return new PromptResponse("SYSTEM", response);
    }

    @PostMapping("/dynamic")
    public PromptResponse dynamic(
            @RequestParam String role,
            @RequestBody PromptRequest request) {

        String response = service.dynamicPrompt(
                role,
                request.message()
        );

        return new PromptResponse("DYNAMIC", response);
    }
}