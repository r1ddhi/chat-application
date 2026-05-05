package com.chat.application.controller;

import com.chat.application.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
//where all the message requests will be coming
public class ChatController {

    @MessageMapping("/sendMessage") //maps web socket messages to destination
    @SendTo("/topic/messages") //where the returned message will be sent to
    public ChatMessage sendMessage(ChatMessage message) {
        return message;
    }

    @GetMapping("/chat") // who ever will be accessing the root URL will be shown the complete chat
    public String chat() {
        return "chat";
    }
}
