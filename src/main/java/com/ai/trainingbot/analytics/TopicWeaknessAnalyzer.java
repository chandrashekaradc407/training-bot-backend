package com.ai.trainingbot.analytics;

import org.springframework.stereotype.Component;

@Component
public class TopicWeaknessAnalyzer {

    public String weakestTopic(
            Long userId
    ) {

        return "SQL Optimization";
    }

    public String strongestTopic(
            Long userId
    ) {

        return "Spring Boot";
    }
}