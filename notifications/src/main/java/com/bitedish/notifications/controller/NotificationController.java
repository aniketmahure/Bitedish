package com.bitedish.notifications.controller;

import com.bitedish.notifications.service.KafkaConsumerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class NotificationController {

    private final KafkaConsumerService kafkaConsumerService;

    public NotificationController(KafkaConsumerService kafkaConsumerService) {
        this.kafkaConsumerService = kafkaConsumerService;
    }

    @GetMapping("/called")
    public ResponseEntity<Map<String, Object>> getLastMessage() {
        Map<String, Object> response = new HashMap<>();
        response.put("lastMessage", kafkaConsumerService.getLastMessage());
        response.put("totalMessages", kafkaConsumerService.getMessages().size());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all-messages")
    public ResponseEntity<Map<String, Object>> getAllMessages() {
        Map<String, Object> response = new HashMap<>();
        response.put("messages", kafkaConsumerService.getAllMessages());
        response.put("count", kafkaConsumerService.getMessages().size());
        return ResponseEntity.ok(response);
    }
}
