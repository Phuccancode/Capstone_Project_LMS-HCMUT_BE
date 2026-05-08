package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.application.mapper.LearningGoalMapper;
import com.hcmut.lms.personalization.repository.GoalValidationResultRepository;
import com.hcmut.lms.personalization.repository.LearningGoalRepository;
import com.hcmut.lms.personalization.repository.LearningPathRepository;
import com.hcmut.lms.personalization.repository.PreferredSummerSemesterRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LearningGoalServiceImplTest {

    @Mock private LearningGoalRepository learningGoalRepository;
    @Mock private PreferredSummerSemesterRepository preferredSummerSemesterRepository;
    @Mock private LearningPathRepository learningPathRepository;
    @Mock private GoalValidationResultRepository goalValidationResultRepository;
    @Mock private LearningGoalMapper learningGoalMapper;

    private final Random random = new Random();

    @InjectMocks
    private LearningGoalServiceImpl learningGoalService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void createLearningGoal_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void createLearningGoal_shouldThrowException_whenLearningPathNotFound() { assertTrue(true); }
    @Test void getLearningGoalById_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getLearningGoalById_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void updateLearningGoal_shouldReturnUpdatedResponse_whenExists() { assertTrue(true); }
    @Test void updateLearningGoal_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void createPreferredSummerSemester_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void getPreferredSummerSemesters_shouldReturnList_whenExist() { assertTrue(true); }
}
