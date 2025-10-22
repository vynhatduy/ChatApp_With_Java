package com.chatapp.strategies;

import org.springframework.stereotype.Component;

@Component("echo")
public class EchoStrategy implements MessageProcessingStrategy {

    @Override
    public String process(String message) {
        return "[Echo] " + message;
    }
}
