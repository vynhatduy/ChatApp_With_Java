package com.chatapp.controllers;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.dtos.PagedResult;
import com.chatapp.services.IChatService;
import com.chatapp.chatbot.ChatbotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bot")
public class BotController {

    private final ChatbotService chatbotService;

    public BotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @GetMapping("/ask")
    public ResponseEntity<String> ask(@RequestParam String q) {
        return ResponseEntity.ok(chatbotService.ask(q));
    }
}
