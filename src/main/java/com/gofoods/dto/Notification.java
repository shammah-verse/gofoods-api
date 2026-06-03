package com.gofoods.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    private String recipientId;
    private String title;
    private String message;
    private String type; // e.g., "FOOD_REQUEST", "REQUEST_ACCEPTED"
}
