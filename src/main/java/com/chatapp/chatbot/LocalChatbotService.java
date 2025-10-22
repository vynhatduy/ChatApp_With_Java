package com.chatapp.chatbot;

public class LocalChatbotService implements ChatbotService {

    @Override
    public String ask(String question) {
        if (question.toLowerCase().contains("hello") || question.toLowerCase().contains("xin chào")) {
            return "Xin chào! Tôi là chatbot cục bộ của bạn.";
        } else if (question.toLowerCase().contains("giờ")) {
            return "Bây giờ là " + java.time.LocalTime.now().toString();
        } else {
            return "Tôi chưa hiểu rõ câu hỏi, vui lòng thử lại!";
        }
    }
}
