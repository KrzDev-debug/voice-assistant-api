package com.voiceai.application.services;

import com.voiceai.domain.entities.Conversation;
import com.voiceai.domain.usecases.AssistantResponse;
import com.voiceai.domain.usecases.GetHistoryUseCase;
import com.voiceai.domain.usecases.ProcessVoiceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Serviço de aplicação que coordena os Use Cases.
 * Pode ser expandido para orquestrar múltiplos Use Cases ou
 * aplicar lógica transversal (logging, métricas, etc.).
 */
@Service
@RequiredArgsConstructor
public class VoiceAssistantService {

    private final ProcessVoiceUseCase processVoiceUseCase;
    private final GetHistoryUseCase getHistoryUseCase;

    public AssistantResponse processVoice(MultipartFile audio, String userId) {
        return processVoiceUseCase.execute(audio, userId);
    }

    public List<Conversation> getHistory(String userId, int page) {
        return getHistoryUseCase.execute(userId, page);
    }
}
