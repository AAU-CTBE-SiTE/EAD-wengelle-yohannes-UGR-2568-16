package com.site.ai_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OllamaService {

    @Value("${ollama.api.url}")
    private String ollamaUrl;

    @Value("${ollama.model}")
    private String model;

    private final RestClient restClient = RestClient.create();

    public String ask(String question, String context) {

        String prompt = """
                You are a database assistant.

                Answer the user's question using ONLY the database
                information provided below.

                If the information is not available, say so.
                Do not invent customers, orders, or payments.

                DATABASE INFORMATION:
                %s

                USER QUESTION:
                %s
                """.formatted(context, question);

        Map<String, Object> request = Map.of(
                "model", model,
                "prompt", prompt,
                "stream", false
        );

        Map response = restClient.post()
                .uri(ollamaUrl)
                .body(request)
                .retrieve()
                .body(Map.class);

        return response.get("response").toString();
    }
}
