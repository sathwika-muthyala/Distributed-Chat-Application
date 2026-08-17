package com.chat.distributed.dto;

import com.chat.distributed.model.ChatMessage.MessageType;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessageDTO {
    private String sender;
    private String content;
    private MessageType type;
}
