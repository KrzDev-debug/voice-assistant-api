package com.voiceai.domain.usecases;

import com.voiceai.domain.entities.Conversation;
import com.voiceai.domain.ports.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Use Case: retorna o histórico paginado de conversas do usuário.
 */
@UseCase
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetHistoryUseCase {

    private final ConversationRepository repository;

    private static final int PAGE_SIZE = 10;

    public List<Conversation> execute(String userId, int page) {
        return repository.findPageByUser(userId, page, PAGE_SIZE);
    }
}
