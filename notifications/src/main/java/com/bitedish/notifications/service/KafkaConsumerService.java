package com.bitedish.notifications.service;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentLinkedQueue;

@Slf4j
@Service
public class KafkaConsumerService {

    @Getter
    private final ConcurrentLinkedQueue<String> messages = new ConcurrentLinkedQueue<>();

    private static final int MAX_MESSAGES = 100; // Keep last 100 messages

    @KafkaListener(topics = "bite-topic", groupId = "bite-group")
    public void listen(@Payload String message) {
        log.info("Received message: {}", message);
        addMessage(message);
    }

    @KafkaListener(topics = "bite-topic", groupId = "bite-group")
    public void listenWithMetadata(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        log.info("Received: {} from partition: {} with offset: {}", message, partition, offset);
        addMessage(message);
    }

    public String getLastMessage() {
        String lastMessage = messages.peek();
        return lastMessage != null ? lastMessage : "No messages received";
    }

    public ConcurrentLinkedQueue<String> getAllMessages() {
        return messages;
    }

    private void addMessage(String message) {
        messages.add(message);
        // Keep only the last MAX_MESSAGES
        if (messages.size() > MAX_MESSAGES) {
            messages.poll();
        }
    }
}