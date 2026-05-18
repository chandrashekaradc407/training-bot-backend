package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.knowledgebase.KnowledgeBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final KnowledgeBaseService knowledgeBaseService;

    @PostMapping(value = "/knowledge/upload")
    public ApiResponse<?> upload(
            @RequestPart MultipartFile file
    ) {
        knowledgeBaseService.upload(file);
        return ApiResponse.builder()
                .success(true)
                .message("Knowledge uploaded and indexed successfully")
                .build();
    }

    @PostMapping("/quiz")
    public ApiResponse<?> createQuiz() {

        return ApiResponse.builder()
                .success(true)
                .message("Quiz created")
                .build();
    }

    @PostMapping("/tips")
    public ApiResponse<?> createTip() {

        return ApiResponse.builder()
                .success(true)
                .message("Tip created")
                .build();
    }
}