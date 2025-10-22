package com.chatapp.config;

import com.chatapp.chatbot.ChatbotService;
import com.chatapp.chatbot.LocalChatbotService;
import com.chatapp.chatbot.OpenAiChatbotService;
import com.chatapp.factories.ServiceFactory;
import com.chatapp.decorators.LoggingChatServiceDecorator;
import com.chatapp.services.ChatServiceImpl;
import com.chatapp.services.IChatService;
import com.chatapp.strategies.MessageProcessingStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.Map;

@Configuration
public class AppConfig {

    @Value("${OPEN_API_KEY:}")
    private String openApiKey;

    @Bean
    public ChatbotService chatbotService() {
        if (openApiKey != null && !openApiKey.isEmpty()) {
            System.out.println("✅ Using OpenAI Chatbot");
            return new OpenAiChatbotService(openApiKey);
        } else {
            System.out.println("⚙️ Using Local Chatbot");
            return new LocalChatbotService();
        }
    }

    @Bean
    @Primary
    public MessageProcessingStrategy messageProcessingStrategy(@Autowired Map<String, MessageProcessingStrategy> strategies) {
        return strategies.getOrDefault("uppercase", strategies.get("echo"));
    }

    @Bean(name = "lowercase")
    public MessageProcessingStrategy lowercaseStrategy() {
        return message -> message.toLowerCase();
    }
}
