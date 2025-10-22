package com.chatapp.controllers;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.services.IChatService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatSocketController {

    private final IChatService chatService;

    public ChatSocketController(IChatService chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/chat.send")
    @SendTo("/topic/messages")
    public ChatMessageDto sendMessage(ChatMessageDto message) {
        return chatService.sendMessage(message);
    }
}
