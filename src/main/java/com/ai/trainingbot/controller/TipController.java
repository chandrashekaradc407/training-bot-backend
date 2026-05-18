package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.entity.Tip;
import com.ai.trainingbot.service.TipService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tips")
@RequiredArgsConstructor
public class TipController {

    private final TipService service;

    @GetMapping("/random")
    public ApiResponse<Tip> random(
            @RequestParam(defaultValue = "ENGLISH")
            String language
    ) {

        return ApiResponse.<Tip>builder()
                .success(true)
                .message("Tip fetched")
                .data(service.random(language))
                .build();
    }
}