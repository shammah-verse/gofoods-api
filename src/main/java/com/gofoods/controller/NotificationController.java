package com.gofoods.controller;

import com.gofoods.dto.Notification;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final SimpMessagingTemplate messagingTemplate;

    public NotificationController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Triggered internally or via HTTP to send a real-time notification to a specific user
    @PostMapping("/send")
    public void sendNotification(@RequestBody Notification notification) {
        // Save to DB if needed, then push to the user's personal topic
        String destination = "/topic/notifications/" + notification.getRecipientId();
        messagingTemplate.convertAndSend(destination, notification);
    }
}
