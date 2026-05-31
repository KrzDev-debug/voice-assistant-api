package com.voiceai.domain.ports;

import com.voiceai.domain.entities.Conversation;
import com.voiceai.domain.entities.Message;

import java.util.List;

/**
 * Porta de saída: abstração para persistência de conversas.
 * Implementada na camada de infraestrutura (ConversationJpaRepository).
 */
public interface ConversationRepository {

    Conversation save(Conversation conversation);

    List<Message> findRecentByUser(String userId, int limit);

    List<Conversation> findPageByUser(String userId, int page, int size);
}
