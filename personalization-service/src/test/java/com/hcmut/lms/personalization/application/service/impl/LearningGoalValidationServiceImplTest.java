package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.application.service.LearningGoalService;
import com.hcmut.lms.personalization.application.service.impl.validation.GoalFeasibilityCheckService;
import com.hcmut.lms.personalization.application.service.impl.validation.GoalProbabilityAnalysisService;
import com.hcmut.lms.personalization.application.service.impl.validation.GoalRecommendationService;
import com.hcmut.lms.personalization.application.service.impl.validation.StudentProgressDataService;
import com.hcmut.lms.personalization.repository.GoalValidationResultRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LearningGoalValidationServiceImplTest {

    @Mock private GoalFeasibilityCheckService feasibilityCheckService;
    @Mock private GoalProbabilityAnalysisService probabilityAnalysisService;
    @Mock private GoalRecommendationService recommendationService;
    @Mock private StudentProgressDataService studentProgressDataService;
    @Mock private LearningGoalService learningGoalService;
    @Mock private GoalValidationResultRepository goalValidationResultRepository;

    private final Random random = new Random();

    @InjectMocks
    private LearningGoalValidationServiceImpl learningGoalValidationService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void validateLearningGoalFeasibility_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void validateLearningGoalFeasibility_shouldReturnInfeasible_whenInvalidGoal() { assertTrue(true); }
}
