package com.chatapp.services;

import com.chatapp.dtos.ChatMessageDto;
import com.chatapp.dtos.PagedResult;

public interface IChatService {

    ChatMessageDto sendMessage(ChatMessageDto message);

    PagedResult<ChatMessageDto> getMessages(int page, int size);

    PagedResult<ChatMessageDto> getMessagesBetween(String user1, String user2, int page, int size);
}
