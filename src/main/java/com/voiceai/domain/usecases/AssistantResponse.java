package com.voiceai.domain.usecases;

/**
 * Resposta do Use Case de processamento de voz.
 *
 * @param transcription texto transcrito pelo Whisper
 * @param aiResponse    resposta gerada pelo Gemini
 */
public record AssistantResponse(
        String transcription,
        String aiResponse
) {}
