package com.ai.trainingbot.service;

import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.request.QuizAnswerRequest;
import com.ai.trainingbot.dto.request.QuizStartRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.dto.response.QuizAnswerResponse;
import com.ai.trainingbot.dto.response.QuizAttemptResponse;
import com.ai.trainingbot.dto.response.QuizResultResponse;
import com.ai.trainingbot.entity.*;
import com.ai.trainingbot.quiz.AdaptiveQuizService;
import com.ai.trainingbot.quiz.QuizEngine;
import com.ai.trainingbot.repository.QuizAnswerRepository;
import com.ai.trainingbot.repository.QuizAttemptRepository;
import com.ai.trainingbot.repository.QuizQuestionRepository;
import com.ai.trainingbot.repository.QuizRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizAnswerRepository quizAnswerRepository;
    private final LeaderboardService leaderboardService;

    private final QuizAttemptRepository
            attemptRepository;

    private final QuizQuestionRepository
            questionRepository;

    private final QuizEngine quizEngine;

    private final AdaptiveQuizService
            adaptiveQuizService;

    @Transactional
    public QuizAttemptResponse startQuiz(
            QuizStartRequest request,
            User user
    ) {

        Quiz quiz =
                quizRepository.findById(
                        request.getQuizId()
                ).orElseThrow();

        QuizAttempt attempt =
                QuizAttempt.builder()
                        .quiz(quiz)
                        .user(user)
                        .startedAt(
                                LocalDateTime.now()
                        )
                        .obtainedScore(0)
                        .totalScore(
                                quiz.getTotalMarks()
                        )
                        .passed(false)
                        .build();

        return QuizAttemptResponse.toResponse(attemptRepository.save(
                attempt
        ));
    }

    @Transactional
    public QuizAnswerResponse submitAnswer(
            QuizAnswerRequest request
    ) {

        QuizAttempt attempt =
                attemptRepository.findById(
                        request.getAttemptId()
                ).orElseThrow();

        QuizQuestion question =
                questionRepository.findById(
                        request.getQuestionId()
                ).orElseThrow();

        boolean correct =
                question.getCorrectAnswer()
                        .equalsIgnoreCase(
                                request.getAnswer()
                        );

        int score =
                correct
                        ? question.getMarks()
                        : 0;

        attempt.setObtainedScore(
                attempt.getObtainedScore()
                        + score
        );

        attempt = attemptRepository.save(attempt);
        leaderboardService.updateLeaderboard(attempt.getUser(), attempt);

        QuizAnswer quizAnswer = QuizAnswer.builder()
                .attempt(attempt)
                .question(question)
                .answer(request.getAnswer())
                .correct(correct)
                .score(score)
                .build();

        quizAnswer = quizAnswerRepository.save(quizAnswer);
        try {
            return QuizAnswerResponse.toResponse(quizAnswer);
        } catch (Exception e) {
            e.printStackTrace();
            return QuizAnswerResponse.builder()
                    .id(quizAnswer.getId())
                    .answer(quizAnswer.getAnswer())
                    .score(quizAnswer.getScore())
                    .correct(quizAnswer.getCorrect())
                    .build();
        }


    }

    public QuizResultResponse result(
            Long attemptId
    ) {

        QuizAttempt attempt =
                attemptRepository.findById(
                        attemptId
                ).orElseThrow();

        return QuizResultResponse.builder()
                .attemptId(
                        attempt.getId()
                )
                .obtainedScore(
                        attempt.getObtainedScore()
                )
                .totalScore(
                        attempt.getTotalScore()
                )
                .passed(
                        attempt.getObtainedScore()
                                >= attempt.getQuiz()
                                .getPassingMarks()
                )
                .build();
    }

    /**
     * Unified AI quiz handler used by orchestrator
     */
    public Mono<ChatResponse> handleQuiz(
            ChatRequest request,
            User user
    ) {

        List<QuizQuestion> questions =
                questionRepository.findAll();

        if (questions.isEmpty()) {

            return Mono.just(
                    ChatResponse.builder()
                            .response(
                                    "No quiz questions available"
                            )
                            .source("QUIZ")
                            .language(
                                    user.getPreferredLanguage()
                                            .name()
                            )
                            .build()
            );
        }

        QuizQuestion nextQuestion =
                adaptiveQuizService.nextQuestion(
                        questions,
                        0
                );

        String response = """
                Quiz Time
                                
                Question:
                %s
                                
                Type:
                %s
                """.formatted(
                nextQuestion.getQuestion(),
                nextQuestion.getQuestionType()
                        .name()
        );

        return Mono.just(
                ChatResponse.builder()
                        .response(response)
                        .source("QUIZ")
                        .language(
                                user.getPreferredLanguage()
                                        .name()
                        )
                        .build()
        );
    }
}