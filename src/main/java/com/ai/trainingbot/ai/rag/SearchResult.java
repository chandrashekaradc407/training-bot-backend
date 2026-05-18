package com.ai.trainingbot.ai.rag;

import lombok.Builder;

@Builder
public record SearchResult(

        String id,

        String article,

        String content,

        double score
) {
}