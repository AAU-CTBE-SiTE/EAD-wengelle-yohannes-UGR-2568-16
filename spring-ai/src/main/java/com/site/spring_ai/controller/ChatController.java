package com.site.spring_ai.controller;

import com.site.spring_ai.service.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResult chat(@RequestBody ChatRequest request) {
        return new ChatResult(chatService.ask(request.question()));
    }

    public record ChatRequest(String question) {}

    public record ChatResult(String answer) {}
}