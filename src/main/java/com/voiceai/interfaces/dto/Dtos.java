package com.voiceai.interfaces.dto;

import com.voiceai.domain.entities.Conversation;
import java.time.LocalDateTime;

// DTO de resposta do assistente
public record AssistantResponseDTO(
        String transcription,
        String aiResponse
) {}

// DTO de histórico de conversas
public record ConversationDTO(
        Long id,
        String userMessage,
        String aiResponse,
        LocalDateTime createdAt
) {
    public static ConversationDTO from(Conversation c) {
        return new ConversationDTO(c.getId(), c.getUserMessage(), c.getAiResponse(), c.getCreatedAt());
    }
}

// DTOs de autenticação
public record LoginRequest(String username, String password) {}
public record RegisterRequest(String username, String password) {}
public record AuthResponse(String token) {}
