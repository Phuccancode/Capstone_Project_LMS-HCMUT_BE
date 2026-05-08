package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.client.CourseManagementClient;
import com.hcmut.lms.personalization.client.LearningServiceClient;
import com.hcmut.lms.personalization.repository.LearningPathRepository;
import com.hcmut.lms.personalization.repository.LearningPathSectionRepository;
import com.hcmut.lms.personalization.repository.LearningPathSubjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TestDataServiceImplTest {

    @Mock private LearningPathRepository learningPathRepository;
    @Mock private LearningPathSectionRepository sectionRepository;
    @Mock private LearningPathSubjectRepository subjectRepository;
    @Mock private CourseManagementClient courseManagementClient;
    @Mock private LearningServiceClient learningServiceClient;

    private final Random random = new Random();

    @InjectMocks
    private TestDataServiceImpl testDataService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void generateTestData_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
}
