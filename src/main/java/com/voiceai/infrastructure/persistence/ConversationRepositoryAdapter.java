package com.voiceai.infrastructure.persistence;

import com.voiceai.domain.entities.Conversation;
import com.voiceai.domain.entities.Message;
import com.voiceai.domain.ports.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter da porta ConversationRepository — bridge entre o domínio e o JPA.
 */
@Component
@RequiredArgsConstructor
public class ConversationRepositoryAdapter implements ConversationRepository {

    private final ConversationJpaRepository jpaRepository;

    @Override
    public Conversation save(Conversation conversation) {
        return jpaRepository.save(conversation);
    }

    @Override
    public List<Message> findRecentByUser(String userId, int limit) {
        List<Conversation> conversations = jpaRepository
                .findByUserIdOrderByCreatedAtDesc(userId, PageRequest.of(0, limit));

        List<Message> messages = new ArrayList<>();
        for (Conversation c : conversations) {
            messages.add(new Message("user", c.getUserMessage()));
            messages.add(new Message("model", c.getAiResponse()));
        }
        return messages;
    }

    @Override
    public List<Conversation> findPageByUser(String userId, int page, int size) {
        return jpaRepository.findByUserIdOrderByCreatedAtDesc(
                userId, PageRequest.of(page, size));
    }
}
