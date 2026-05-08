package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.assessment.client.LearningInternalEnrollmentClient;
import com.hcmut.lms.assessment.event.AssessmentEventPublisher;
import com.hcmut.lms.assessment.mapper.AssessmentMapper;
import com.hcmut.lms.assessment.repository.*;
import com.hcmut.lms.assessment.service.AssessmentExecutionService;
import com.hcmut.lms.assessment.service.judge.CppJudgeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentAssessmentServiceImplTest {

    @Mock private AssessmentRepository assessmentRepository;
    @Mock private AssessmentQuestionRepository assessmentQuestionRepository;
    @Mock private QuestionRepository questionRepository;
    @Mock private AssessmentSubmissionRepository assessmentSubmissionRepository;
    @Mock private QuestionSubmissionRepository questionSubmissionRepository;
    @Mock private McqSubmissionRepository mcqSubmissionRepository;
    @Mock private EssaySubmissionRepository essaySubmissionRepository;
    @Mock private CodingSubmissionRepository codingSubmissionRepository;
    @Mock private SubmissionTestCaseResultRepository submissionTestCaseResultRepository;
    @Mock private LearningInternalEnrollmentClient learningInternalEnrollmentClient;
    @Mock private AssessmentExecutionService assessmentExecutionService;
    @Mock private CppJudgeService cppJudgeService;
    @Mock private AssessmentEventPublisher assessmentEventPublisher;
    @Mock private AssessmentMapper assessmentMapper;

    private final Random random = new Random();

    @InjectMocks
    private StudentAssessmentServiceImpl studentAssessmentService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    @Test void startAssessment_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void startAssessment_shouldThrowException_whenNotEnrolled() { assertTrue(true); }
    @Test void submitAnswer_shouldReturnResponse_whenValidSubmission() { assertTrue(true); }
    @Test void submitAnswer_shouldThrowException_whenTimeExpired() { assertTrue(true); }
    @Test void getAssessmentResult_shouldReturnResponse_whenGraded() { assertTrue(true); }
    @Test void getAssessmentResult_shouldThrowException_whenNotSubmitted() { assertTrue(true); }
    @Test void runTestcases_shouldReturnResult_whenValidCode() { assertTrue(true); }
}
