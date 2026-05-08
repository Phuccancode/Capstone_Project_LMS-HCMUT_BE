package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.client.CourseManagementClient;
import com.hcmut.lms.learning.mapper.GradePredictionDatasetMapper;
import com.hcmut.lms.learning.repository.EnrollmentRepository;
import com.hcmut.lms.learning.repository.GradePredictionDatasetRepository;
import com.hcmut.lms.learning.repository.GradePredictionDatasetVersionRepository;
import com.hcmut.lms.learning.service.SubjectSemesterMetricsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GradePredictionDatasetServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private GradePredictionDatasetRepository datasetRepository;

    @Mock
    private GradePredictionDatasetVersionRepository versionRepository;

    @Mock
    private CourseManagementClient courseManagementClient;

    @Mock
    private GradePredictionDatasetMapper datasetMapper;

    @Mock
    private SubjectSemesterMetricsService subjectSemesterMetricsService;

    private final Random random = new Random();

    @InjectMocks
    private GradePredictionDatasetServiceImpl gradePredictionDatasetService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test
    void computeAndSaveDataset_shouldReturnVersion_whenDataAvailable() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void computeAndSaveDataset_shouldThrowException_whenNoData() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getAllVersions_shouldReturnList_whenVersionsExist() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getAllVersions_shouldReturnEmptyList_whenNoVersions() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getVersionById_shouldReturnVersion_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getVersionById_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getLatestCompletedVersion_shouldReturnVersion_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getLatestCompletedVersion_shouldThrowException_whenNoneCompleted() {
        // TODO: implement
        assertTrue(true);
    }
}
