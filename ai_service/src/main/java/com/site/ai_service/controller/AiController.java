package com.site.ai_service.controller;

import com.site.ai_service.service.AiDataService;
import com.site.ai_service.service.OllamaService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final OllamaService ollamaService;
    private final AiDataService aiDataService;

    public AiController(
            OllamaService ollamaService,
            AiDataService aiDataService) {

        this.ollamaService = ollamaService;
        this.aiDataService = aiDataService;
    }

    @PostMapping("/ask")
    public Map<String, String> ask(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");

        String context = aiDataService.getAllData();

        String answer = ollamaService.ask(question, context);

        return Map.of(
                "question", question,
                "answer", answer
        );
    }
}
