package com.voiceai.infrastructure.gemini;

import com.voiceai.domain.entities.Message;
import com.voiceai.domain.ports.AIAssistantPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação de AIAssistantPort usando a API Gemini do Google via OpenFeign.
 * Inclui system prompt em PT-BR e histórico de mensagens como contexto.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class GeminiClient implements AIAssistantPort {

    private final GeminiFeignClient feignClient;

    @Value("${gemini.api-key}")
    private String apiKey;

    private static final String SYSTEM_PROMPT = """
            Você é um assistente virtual inteligente.
            Responda de forma clara, concisa e útil.
            Sempre responda em português brasileiro.
            Seja amigável e empático nas respostas.
            """;

    @Override
    public String chat(String message, List<Message> history) {
        log.debug("Enviando mensagem ao Gemini com {} mensagens de histórico", history.size());

        List<GeminiContent> contents = buildContents(message, history);

        GeminiContent systemInstruction = GeminiContent.ofText("user", SYSTEM_PROMPT);

        GeminiRequest request = GeminiRequest.builder()
                .contents(contents)
                .systemInstruction(systemInstruction)
                .build();

        GeminiResponse response = feignClient.generateContent(apiKey, request);

        String aiText = response.getCandidates()
                .get(0)
                .getContent()
                .getParts()
                .get(0)
                .getText();

        log.debug("Resposta Gemini recebida ({} chars)", aiText.length());
        return aiText;
    }

    private List<GeminiContent> buildContents(String message, List<Message> history) {
        List<GeminiContent> contents = new ArrayList<>();

        // Adiciona histórico como contexto
        for (Message msg : history) {
            contents.add(GeminiContent.ofText(msg.getRole(), msg.getContent()));
        }

        // Adiciona mensagem atual
        contents.add(GeminiContent.ofText("user", message));

        return contents;
    }
}
