package com.chatapp.decorators;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.dtos.PagedResult;
import com.chatapp.services.IChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingChatServiceDecorator implements IChatService {

    private static final Logger log = LoggerFactory.getLogger(LoggingChatServiceDecorator.class);
    private final IChatService inner;

    public LoggingChatServiceDecorator(IChatService inner) {
        this.inner = inner;
    }

    @Override
    public ChatMessageDto sendMessage(ChatMessageDto dto) {
        log.info("Sending message from {} to {}", dto.getSender(), dto.getReceiver());
        var result = inner.sendMessage(dto);
        log.info("Message saved with id {}", result.getId());
        return result;
    }

    @Override
    public PagedResult<ChatMessageDto> getMessages(int page, int size) {
        log.info("Fetching messages, page {}, size {}", page, size);
        return inner.getMessages(page, size);
    }

    @Override
    public PagedResult<ChatMessageDto> getMessagesBetween(String user1, String user2, int page, int size) {
        log.info("Fetching chat between {} and {}, page {}, size {}", user1, user2, page, size);
        return inner.getMessagesBetween(user1, user2, page, size);
    }
}
