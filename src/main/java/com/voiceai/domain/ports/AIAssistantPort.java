package com.voiceai.domain.ports;

import com.voiceai.domain.entities.Message;

import java.util.List;

/**
 * Porta de saída: abstração para geração de resposta com IA.
 * Implementada na camada de infraestrutura (GeminiClient).
 */
public interface AIAssistantPort {

    /**
     * Gera uma resposta inteligente com base na mensagem e histórico.
     *
     * @param message mensagem atual do usuário
     * @param history histórico recente de mensagens para contexto
     * @return resposta gerada pela IA
     */
    String chat(String message, List<Message> history);
}
