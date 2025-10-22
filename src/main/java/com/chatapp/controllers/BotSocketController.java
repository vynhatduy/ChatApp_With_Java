package com.chatapp.controllers;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.chatbot.ChatbotService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class BotSocketController {

    private final ChatbotService chatbotService;

    public BotSocketController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @MessageMapping("/bot.ask")
    @SendTo("/topic/bot-reply")
    public ChatMessageDto handleBotQuestion(ChatMessageDto message) {
        String reply = chatbotService.ask(message.getContent());
        return new ChatMessageDto(
                null,
                "🤖 Bot",
                reply,
                message.getSender()
        );
    }
}
