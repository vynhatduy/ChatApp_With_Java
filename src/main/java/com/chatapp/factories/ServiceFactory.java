package com.chatapp.factories;

import com.chatapp.chatbot.ChatbotService;
import com.chatapp.chatbot.LocalChatbotService;
import com.chatapp.chatbot.OpenAiChatbotService;

public class ServiceFactory {

    public static ChatbotService createChatbotService(String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("⚙️ Sử dụng Local Chatbot (không có OPEN_API_KEY)");
            return new LocalChatbotService();
        }
        System.out.println("✅ Sử dụng OpenAI Chatbot (API key đã cấu hình)");
        return new OpenAiChatbotService(apiKey);
    }
}
