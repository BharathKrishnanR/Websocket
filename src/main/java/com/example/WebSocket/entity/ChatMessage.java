package com.example.WebSocket.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    private String type; // JOIN, LEAVE, CHAT, PRIVATE
    private String content;
    private String sender;
    private String receiver; // For private messages
    private LocalDateTime timestamp;
}
