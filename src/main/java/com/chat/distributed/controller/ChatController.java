package com.chat.distributed.controller;

import com.chat.distributed.dto.ChatMessageDTO;
import com.chat.distributed.model.ChatMessage;
import com.chat.distributed.model.User;
import com.chat.distributed.repository.UserRepository;
import com.chat.distributed.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final MessageService messageService;
    private final UserRepository userRepository;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessageDTO chatMessageDTO) {
        User user = userRepository.findByUsername(chatMessageDTO.getSender())
                .orElseGet(() -> userRepository.save(User.builder()
                        .username(chatMessageDTO.getSender())
                        .displayName(chatMessageDTO.getSender())
                        .build()));

        ChatMessage chatMessage = ChatMessage.builder()
                .user(user)
                .content(chatMessageDTO.getContent())
                .type(chatMessageDTO.getType())
                .build();

        messageService.processMessage(chatMessage);
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload ChatMessageDTO chatMessageDTO) {
        User user = userRepository.findByUsername(chatMessageDTO.getSender())
                .orElseGet(() -> userRepository.save(User.builder()
                        .username(chatMessageDTO.getSender())
                        .displayName(chatMessageDTO.getSender())
                        .build()));

        ChatMessage chatMessage = ChatMessage.builder()
                .user(user)
                .content(chatMessageDTO.getSender() + " joined!")
                .type(ChatMessage.MessageType.JOIN)
                .build();

        messageService.processMessage(chatMessage);
    }
}
