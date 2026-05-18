package com.ai.trainingbot.ai.rag;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkingService {

    public List<String> chunk(
            String content
    ) {

        List<String> chunks =
                new ArrayList<>();

        int chunkSize = 500;

        for (int i = 0;
             i < content.length();
             i += chunkSize) {

            chunks.add(
                    content.substring(
                            i,
                            Math.min(
                                    content.length(),
                                    i + chunkSize
                            )
                    )
            );
        }

        return chunks;
    }
}