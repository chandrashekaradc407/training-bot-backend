package com.ai.trainingbot.repository;

import com.ai.trainingbot.entity.ChatHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatHistoryRepository
        extends JpaRepository<ChatHistory, Long> {

    List<ChatHistory> findTop10BySessionIdOrderByCreatedDateDesc(
            String sessionId
    );
}