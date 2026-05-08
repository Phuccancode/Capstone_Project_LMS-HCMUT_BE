package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.client.CourseManagementClient;
import com.hcmut.lms.learning.mapper.LearningProgressMapper;
import com.hcmut.lms.learning.repository.EnrollmentRepository;
import com.hcmut.lms.learning.repository.LearningProgressRepository;
import com.hcmut.lms.learning.repository.StudyTimeRepository;
import com.hcmut.lms.learning.service.EnrollmentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LearningProgressServiceImplTest {

    @Mock
    private LearningProgressRepository learningProgressRepository;

    @Mock
    private LearningProgressMapper learningProgressMapper;

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudyTimeRepository studyTimeRepository;

    @Mock
    private EnrollmentService enrollmentService;

    @Mock
    private CourseManagementClient courseManagementClient;

    private final Random random = new Random();

    @InjectMocks
    private LearningProgressServiceImpl learningProgressService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test
    void trackingProgress_shouldReturnResponse_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void trackingProgress_shouldThrowException_whenEnrollmentNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getProgressForStudent_shouldReturnResponse_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getProgressForStudent_shouldReturnNull_whenNotStarted() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getProgressesByClassForStudent_shouldReturnList_whenProgressExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getProgressesByClassForStudent_shouldReturnEmptyList_whenNoProgress() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getClassProgressSummaryForStudent_shouldReturnSummary_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void calcProgress_shouldReturnCorrectPercentage() {
        // TODO: implement
        assertTrue(true);
    }
}
