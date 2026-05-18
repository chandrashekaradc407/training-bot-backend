package com.ai.trainingbot.leaderboard;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LeaderboardScheduler {

    private final LeaderboardManager manager;

    @Scheduled(cron = "0 */30 * * * ?")
    public void refreshLeaderboard() {

        log.info(
                "Refreshing leaderboard"
        );

        manager.generate();
    }
}