package com.ai.trainingbot.knowledgebase;

import com.ai.trainingbot.ai.embeddings.EmbeddingService;
import com.ai.trainingbot.entity.KnowledgeArticle;
import com.ai.trainingbot.repository.KnowledgeArticleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class KnowledgeBaseService {

    private final KnowledgeArticleRepository repository;
    private final MarkdownParser parser;
    private final EmbeddingService embeddingService;

    public void upload(
            MultipartFile file
    ) {

        try {

            String raw =
                    new String(
                            file.getBytes(),
                            StandardCharsets.UTF_8
                    );

            String cleaned =
                    parser.clean(raw);

            KnowledgeArticle article =
                    KnowledgeArticle.builder()
                            .title(file.getOriginalFilename())
                            .fileName(file.getOriginalFilename())
                            .content(cleaned)
                            .language("ENGLISH")
                            .uploadedDate(
                                    LocalDateTime.now()
                            )
                            .build();

            repository.save(article);

            embeddingService.storeEmbeddings(
                    article.getTitle(),
                    List.of(cleaned)
            );

            log.info(
                    "Knowledge article uploaded {}",
                    file.getOriginalFilename()
            );

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Failed to upload knowledge article",
                    ex
            );
        }
    }
}