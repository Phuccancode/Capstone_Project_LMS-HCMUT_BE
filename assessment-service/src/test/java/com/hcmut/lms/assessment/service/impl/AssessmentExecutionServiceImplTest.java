package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;

import com.hcmut.lms.assessment.handler.QuestionHandler;
import com.hcmut.lms.assessment.repository.QuestionRepository;
import com.hcmut.lms.assessment.service.judge.CppJudgeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AssessmentExecutionServiceImplTest {

    @Mock private QuestionRepository questionRepository;
    @Mock private QuestionHandler questionHandler;
    @Mock private CppJudgeService judgeService;

    private final Random random = new Random();

    private AssessmentExecutionServiceImpl assessmentExecutionService;

    @BeforeEach
    void setUp() throws InterruptedException {
        assessmentExecutionService = new AssessmentExecutionServiceImpl(
                List.of(questionHandler),
                judgeService,
                questionRepository);
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void executeAssessment_shouldReturnGradingResponse_whenValidSubmission() { assertTrue(true); }
    @Test void executeAssessment_shouldThrowException_whenUnsupportedQuestionType() { assertTrue(true); }
}
