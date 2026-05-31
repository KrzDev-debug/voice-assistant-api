package com.voiceai.domain.usecases;

import com.voiceai.domain.entities.Conversation;
import com.voiceai.domain.entities.Message;
import com.voiceai.domain.ports.AIAssistantPort;
import com.voiceai.domain.ports.ConversationRepository;
import com.voiceai.domain.ports.SpeechToTextPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Use Case principal: orquestra o fluxo de processamento de voz.
 *
 * Fluxo:
 *   1. Transcreve áudio → texto (Whisper)
 *   2. Busca histórico para contexto
 *   3. Gera resposta inteligente (Gemini)
 *   4. Persiste a conversa
 *   5. Retorna transcrição + resposta
 */
@UseCase
@Transactional
@RequiredArgsConstructor
@Slf4j
public class ProcessVoiceUseCase {

    private final SpeechToTextPort speechToText;
    private final AIAssistantPort aiAssistant;
    private final ConversationRepository repository;

    public AssistantResponse execute(MultipartFile audio, String userId) {
        log.info("Iniciando processamento de voz para usuário: {}", userId);

        // 1. Transcreve áudio → texto (Whisper)
        byte[] audioBytes = extractBytes(audio);
        String transcription = speechToText.transcribe(audioBytes);
        log.info("Transcrição concluída: '{}'", transcription);

        // 2. Busca histórico para contexto
        List<Message> history = repository.findRecentByUser(userId, 10);

        // 3. Gera resposta inteligente (Gemini)
        String aiResponse = aiAssistant.chat(transcription, history);
        log.info("Resposta IA gerada para userId: {}", userId);

        // 4. Persiste a conversa
        Conversation conversation = Conversation.builder()
                .userId(userId)
                .userMessage(transcription)
                .aiResponse(aiResponse)
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(conversation);

        return new AssistantResponse(transcription, aiResponse);
    }

    private byte[] extractBytes(MultipartFile audio) {
        try {
            return audio.getBytes();
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao ler arquivo de áudio: " + e.getMessage(), e);
        }
    }
}
