package com.ai.trainingbot.ai.memory;

import com.ai.trainingbot.entity.ChatHistory;
import com.ai.trainingbot.repository.ChatHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationMemoryService {

    private final ChatHistoryRepository repository;

    public List<ChatHistory> history(
            String sessionId
    ) {

        return repository
                .findTop10BySessionIdOrderByCreatedDateDesc(
                        sessionId
                );
    }

    public void save(ChatHistory history) {

        repository.save(history);
    }
}