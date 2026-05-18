package com.ai.trainingbot.ai.rag;

import com.ai.trainingbot.ai.embeddings.EmbeddingService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MarkdownLoader {

    private final EmbeddingService embeddingService;

    @PostConstruct
    public void loadKnowledgeBase() {

        try {

            Path path =
                    Paths.get("knowledgebase/knowledge-base");

            /**
             * Create directory automatically
             */
            if (!Files.exists(path)) {

                Files.createDirectories(path);

                log.warn(
                        "Knowledge base directory created: {}",
                        path.toAbsolutePath()
                );

                return;
            }

            Files.walk(path)
                    .filter(Files::isRegularFile)
                    .forEach(this::processFile);

            log.info(
                    "Knowledge base loaded successfully"
            );

        } catch (Exception ex) {

            log.error(
                    "Failed to load knowledge base",
                    ex
            );
        }
    }

    private void processFile(Path file) {

        try {

            String content =
                    Files.readString(file);

            List<String> chunks =
                    IntelligentChunker.chunk(content);

            embeddingService.storeEmbeddings(
                    file.getFileName().toString(),
                    chunks
            );

            log.info(
                    "Processed knowledge file: {}",
                    file.getFileName()
            );

        } catch (Exception ex) {

            log.error(
                    "Failed processing {}",
                    file,
                    ex
            );
        }
    }
}