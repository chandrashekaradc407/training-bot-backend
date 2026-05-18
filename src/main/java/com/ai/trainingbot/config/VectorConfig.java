package com.ai.trainingbot.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class VectorConfig {

    private final JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void initializeVectorTable() {

        try {

            jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS knowledge_embedding (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    article_name VARCHAR(255),
                    content LONGTEXT,
                    embedding LONGTEXT
                )
            """);

            log.info(
                    "Knowledge embedding table initialized"
            );

        } catch (Exception e) {

            log.error(
                    "Failed to initialize knowledge_embedding table",
                    e
            );
        }
    }
}