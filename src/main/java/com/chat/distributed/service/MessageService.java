package com.chat.distributed.service;

import com.chat.distributed.config.RedisConfig;
import com.chat.distributed.model.ChatMessage;
import com.chat.distributed.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageService {

    private final ChatMessageRepository chatMessageRepository;
    private final RedisTemplate<String, Object> redisTemplate;
    private final ChannelTopic topic;

    @Transactional
    public ChatMessage processMessage(ChatMessage message) {
        message.setTimestamp(LocalDateTime.now());

        // 1. Persist to Database
        ChatMessage savedMessage = chatMessageRepository.save(message);
        log.info("Message saved to DB: {}", savedMessage.getId());

        // 2. Publish to Redis for distribution to other instances
        redisTemplate.convertAndSend(topic.getTopic(), savedMessage);
        log.info("Message published to Redis topic: {}", RedisConfig.CHAT_TOPIC);

        return savedMessage;
    }
}
