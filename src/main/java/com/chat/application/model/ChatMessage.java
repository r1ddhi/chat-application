package com.chat.application.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //lombok > getters and setters
@NoArgsConstructor
//basic template for the chat messages that are going to flow
public class ChatMessage {
    private Long id;
    private String sender;
    private String content;
}
