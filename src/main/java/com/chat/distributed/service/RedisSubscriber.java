package com.chat.distributed.service;

import com.chat.distributed.model.ChatMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisSubscriber {

    private final SimpMessagingTemplate messagingTemplate;

    public void onMessage(ChatMessage message) {
        log.info("Received message from Redis: {}", message.getContent());
        // Push the message to all clients subscribed to /topic/public
        messagingTemplate.convertAndSend("/topic/public", message);
    }
}
