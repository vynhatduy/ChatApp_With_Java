package com.chatapp.strategies;

import org.springframework.stereotype.Component;

@Component("uppercase")
public class UppercaseStrategy implements MessageProcessingStrategy {

    @Override
    public String process(String message) {
        return message.toUpperCase();
    }
}
