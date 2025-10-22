package com.chatapp.services;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.dtos.PagedResult;
import com.chatapp.models.ChatMessage;
import com.chatapp.repositories.ChatMessageRepository;
import com.chatapp.strategies.MessageProcessingStrategy;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements IChatService {

    private final ChatMessageRepository repo;
    private final MessageProcessingStrategy strategy;

    public ChatServiceImpl(ChatMessageRepository repo,
            @Qualifier("echo") MessageProcessingStrategy strategy) {
        this.repo = repo;
        this.strategy = strategy;
    }

    @Override
    @Transactional
    public ChatMessageDto sendMessage(ChatMessageDto dto) {
        ChatMessage msg = new ChatMessage();
        msg.setSender(dto.getSender());
        msg.setReceiver(dto.getReceiver());
        msg.setContent(dto.getContent());
        msg.setCreatedAt(LocalDateTime.now());

        repo.save(msg);

        return new ChatMessageDto(msg.getId(), msg.getSender(), msg.getContent(), msg.getReceiver());
    }

    @Override
    public PagedResult<ChatMessageDto> getMessages(int page, int size) {
        var p = repo.findAll(PageRequest.of(page, size));
        var items = p.getContent().stream()
                .map(m -> new ChatMessageDto(m.getId(), m.getSender(), m.getContent(), m.getReceiver()))
                .collect(Collectors.toList());
        return new PagedResult<>(items, p.getTotalElements());
    }

    @Override
    public PagedResult<ChatMessageDto> getMessagesBetween(String user1, String user2, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        var messages = repo.findBySenderAndReceiver(user1, user2, user2, user1, pageable);
        return new PagedResult<>(
                messages.getContent().stream()
                        .map(m -> new ChatMessageDto(m.getId(), m.getSender(), m.getContent(), m.getReceiver()))
                        .collect(Collectors.toList()),
                messages.getTotalElements(),
                page,
                size
        );
    }
}
