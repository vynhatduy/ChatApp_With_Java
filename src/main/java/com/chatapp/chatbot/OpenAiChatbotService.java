package com.chatapp.chatbot;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

public class OpenAiChatbotService implements ChatbotService {

    private final String apiKey;
    private final RestTemplate restTemplate = new RestTemplate();

    public OpenAiChatbotService(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String ask(String question) {
        String apiUrl = "https://api.openai.com/v1/chat/completions";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4.1-mini");
        body.put("messages", new Object[]{
            Map.of("role", "user", "content", question)
        });

        try {
            ResponseEntity<Map> response
                    = restTemplate.postForEntity(apiUrl, new HttpEntity<>(body, headers), Map.class);

            Map<String, Object> choice = (Map<String, Object>) ((java.util.List<?>) response.getBody().get("choices")).get(0);
            Map<String, String> message = (Map<String, String>) choice.get("message");
            return message.get("content");
        } catch (Exception e) {
            return "Lỗi khi gọi OpenAI API: " + e.getMessage();
        }
    }
}
