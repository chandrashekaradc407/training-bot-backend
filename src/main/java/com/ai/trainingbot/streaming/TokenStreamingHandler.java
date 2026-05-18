package com.ai.trainingbot.streaming;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class TokenStreamingHandler {

    public void onToken(
            String token
    ) {

        log.info(
                "Streaming token: {}",
                token
        );
    }

    public void onComplete() {

        log.info(
                "Streaming completed"
        );
    }

    public void onError(
            Throwable throwable
    ) {

        log.error(
                "Streaming error",
                throwable
        );
    }
}