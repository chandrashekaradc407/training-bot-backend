package com.ai.trainingbot.config;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class GracefulShutdownConfig {

    @PreDestroy
    public void shutdown() {

        log.info(
                "Gracefully shutting down Training Bot"
        );
    }
}