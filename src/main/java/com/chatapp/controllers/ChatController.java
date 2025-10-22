package com.chatapp.controllers;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.dtos.PagedResult;
import com.chatapp.services.IChatService;
import com.chatapp.chatbot.ChatbotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final IChatService chatService;

    public ChatController(IChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/send")
    public ResponseEntity<ChatMessageDto> send(@RequestBody ChatMessageDto dto) {
        ChatMessageDto res = chatService.sendMessage(dto);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/messages")
    public ResponseEntity<PagedResult<ChatMessageDto>> getMessages(
            @RequestParam String user1,
            @RequestParam String user2,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(chatService.getMessagesBetween(user1, user2, page, size));
    }
}
