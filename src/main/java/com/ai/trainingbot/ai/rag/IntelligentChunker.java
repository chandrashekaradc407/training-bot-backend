package com.ai.trainingbot.ai.rag;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class IntelligentChunker {

    private static final int CHUNK_SIZE = 500;

    private static final int CHUNK_OVERLAP = 100;

    public static List<String> chunk(
            String content
    ) {

        List<String> chunks =
                new ArrayList<>();

        if (content == null
                || content.isBlank()) {

            return chunks;
        }

        int start = 0;

        while (start < content.length()) {

            int end =
                    Math.min(
                            start + CHUNK_SIZE,
                            content.length()
                    );

            String chunk =
                    content.substring(start, end);

            chunks.add(chunk);

            start =
                    end - CHUNK_OVERLAP;

            if (start < 0) {
                start = 0;
            }

            if (start >= content.length()) {
                break;
            }
        }

        log.info(
                "Generated {} chunks",
                chunks.size()
        );

        return chunks;
    }
}