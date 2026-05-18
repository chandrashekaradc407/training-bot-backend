package com.ai.trainingbot.config;

import io.github.bucket4j.*;
import org.springframework.context.annotation.*;

import java.time.Duration;

@Configuration
public class RateLimiterConfig {

    @Bean
    public Bucket bucket() {

        Bandwidth limit =
                Bandwidth.classic(
                        100,
                        Refill.greedy(
                                100,
                                Duration.ofMinutes(1)
                        )
                );

        return Bucket.builder()
                .addLimit(limit)
                .build();
    }
}