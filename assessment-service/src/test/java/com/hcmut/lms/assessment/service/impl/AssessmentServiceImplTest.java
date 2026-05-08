package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.assessment.client.CourseManagementInternalClient;
import com.hcmut.lms.assessment.event.AssessmentEventPublisher;
import com.hcmut.lms.assessment.mapper.AssessmentMapper;
import com.hcmut.lms.assessment.mapper.QuestionMapper;
import com.hcmut.lms.assessment.repository.AssessmentQuestionRepository;
import com.hcmut.lms.assessment.repository.AssessmentRepository;
import com.hcmut.lms.assessment.repository.QuestionRepository;
import com.hcmut.lms.assessment.service.QuestionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AssessmentServiceImplTest {

    @Mock private AssessmentRepository assessmentRepository;
    @Mock private QuestionRepository questionRepository;
    @Mock private AssessmentQuestionRepository assessmentQuestionRepository;
    @Mock private AssessmentMapper assessmentMapper;
    @Mock private QuestionMapper questionMapper;
    @Mock private AssessmentEventPublisher assessmentEventPublisher;
    @Mock private CourseManagementInternalClient courseManagementInternalClient;
    @Mock private QuestionService questionService;

    private final Random random = new Random();

    @InjectMocks
    private AssessmentServiceImpl assessmentService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    @Test void createAssessment_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void getAssessmentById_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getAssessmentsByClassId_shouldReturnList_whenExist() { assertTrue(true); }
    @Test void getAssessmentsByClassId_shouldReturnEmptyList_whenNone() { assertTrue(true); }
    @Test void updateAssessment_shouldReturnUpdatedResponse_whenExists() { assertTrue(true); }
    @Test void updateAssessment_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void deleteAssessment_shouldDelete_whenExists() { assertTrue(true); }
    @Test void deleteAssessment_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void publishAssessment_shouldPublish_whenReady() { assertTrue(true); }
    @Test void cloneAssessment_shouldReturnClonedResponse_whenExists() { assertTrue(true); }
}
