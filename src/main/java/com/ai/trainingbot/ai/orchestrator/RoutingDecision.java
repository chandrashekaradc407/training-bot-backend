package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.enums.IntentType;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RoutingDecision {

    private IntentType intentType;

    private boolean useRag;

    private boolean useMemory;

    private boolean useRecommendation;
}