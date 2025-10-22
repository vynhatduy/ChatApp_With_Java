package com.chatapp.dtos;

public class ChatMessageDto {

    private Long id;
    private String sender;
    private String content;
    private String receiver;

    public ChatMessageDto() {
    }

    public ChatMessageDto(Long id, String sender, String content, String receiver) {
        this.id = id;
        this.sender = sender;
        this.content = content;
        this.receiver = receiver;

    }

    // getters/setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
