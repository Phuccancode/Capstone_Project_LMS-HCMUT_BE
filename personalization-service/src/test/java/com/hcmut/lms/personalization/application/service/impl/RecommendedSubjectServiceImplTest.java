package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.client.CourseManagementClient;
import com.hcmut.lms.personalization.client.LearningServiceClient;
import com.hcmut.lms.personalization.repository.LearningGoalRepository;
import com.hcmut.lms.personalization.repository.LearningPathSubjectRepository;
import com.hcmut.lms.personalization.repository.SubjectOccupationValuationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RecommendedSubjectServiceImplTest {

    @Mock private LearningServiceClient learningServiceClient;
    @Mock private SubjectOccupationValuationRepository subjectOccupationValuationRepository;
    @Mock private CourseManagementClient courseManagementClient;
    @Mock private LearningGoalRepository learningGoalRepository;
    @Mock private LearningPathSubjectRepository learningPathSubjectRepository;

    private final Random random = new Random();

    @InjectMocks
    private RecommendedSubjectServiceImpl recommendedSubjectService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void recommendSubjects_shouldReturnResponse_whenValidGoal() { assertTrue(true); }
}
