package com.voiceai.interfaces.controllers;

import com.voiceai.application.services.VoiceAssistantService;
import com.voiceai.domain.usecases.AssistantResponse;
import com.voiceai.interfaces.dto.AssistantResponseDTO;
import com.voiceai.interfaces.dto.ConversationDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Controller REST da API de assistente por voz.
 * Delega tudo para a camada de serviço — sem lógica de negócio aqui.
 */
@RestController
@RequestMapping("/api/v1/assistant")
@RequiredArgsConstructor
public class VoiceAssistantController {

    private final VoiceAssistantService voiceAssistantService;

    /**
     * Processa um arquivo de áudio e retorna a transcrição + resposta da IA.
     */
    @PostMapping(value = "/voice", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AssistantResponseDTO> processVoice(
            @RequestParam("audio") MultipartFile audio,
            @AuthenticationPrincipal UserDetails user
    ) {
        AssistantResponse response = voiceAssistantService.processVoice(audio, user.getUsername());
        return ResponseEntity.ok(new AssistantResponseDTO(response.transcription(), response.aiResponse()));
    }

    /**
     * Retorna o histórico paginado de conversas do usuário autenticado.
     */
    @GetMapping("/history")
    public ResponseEntity<List<ConversationDTO>> getHistory(
            @AuthenticationPrincipal UserDetails user,
            @RequestParam(defaultValue = "0") int page
    ) {
        List<ConversationDTO> history = voiceAssistantService
                .getHistory(user.getUsername(), page)
                .stream()
                .map(ConversationDTO::from)
                .toList();

        return ResponseEntity.ok(history);
    }
}
