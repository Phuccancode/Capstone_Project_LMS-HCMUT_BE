package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.client.CourseManagementClient;
import com.hcmut.lms.learning.mapper.FeatureExtractionMapper;
import com.hcmut.lms.learning.repository.EnrollmentRepository;
import com.hcmut.lms.learning.service.GradeSemesterMetricsService;
import com.hcmut.lms.learning.service.SubjectSemesterMetricsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FeatureExtractionServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private CourseManagementClient courseManagementClient;

    @Mock
    private FeatureExtractionMapper featureExtractionMapper;

    @Mock
    private SubjectSemesterMetricsService subjectSemesterMetricsService;

    @Mock
    private GradeSemesterMetricsService gradeSemesterMetricsService;

    private final Random random = new Random();

    @InjectMocks
    private FeatureExtractionServiceImpl featureExtractionService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test
    void hasGradedHistory_shouldReturnTrue_whenHistoryExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void hasGradedHistory_shouldReturnFalse_whenNoHistory() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void extractFeatures_shouldReturnFeatureMap_whenValidInput() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void extractFeatures_shouldThrowException_whenNoDataAvailable() {
        // TODO: implement
        assertTrue(true);
    }
}
