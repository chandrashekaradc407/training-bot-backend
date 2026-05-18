package com.ai.trainingbot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuditLoggingService {

    public void log(
            String action,
            String username
    ) {

        log.info(
                "AUDIT => user={}, action={}",
                username,
                action
        );
    }
}