package com.gofoods.controller;

import com.gofoods.dto.ChatMessage;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat/{chatId}")
    public void sendMessage(@DestinationVariable String chatId, @Payload ChatMessage chatMessage) {
        // Here you would typically save the message to the database first
        
        // Broadcast to all subscribers of this specific chat
        messagingTemplate.convertAndSend("/topic/chat/" + chatId, chatMessage);
    }
}
