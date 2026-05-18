package com.ai.trainingbot.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handle(
            Exception ex
    ) {

        log.error("Unhandled error", ex);

        return ResponseEntity.status(500)
                .body(
                        new ApiError(
                                "INTERNAL_SERVER_ERROR",
                                ex.getMessage()
                        )
                );
    }
}