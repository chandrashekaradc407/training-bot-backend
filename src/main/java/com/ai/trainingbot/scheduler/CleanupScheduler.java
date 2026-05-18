package com.ai.trainingbot.scheduler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CleanupScheduler {

    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanupLogs() {

        log.info(
                "Running scheduled cleanup"
        );
    }
}