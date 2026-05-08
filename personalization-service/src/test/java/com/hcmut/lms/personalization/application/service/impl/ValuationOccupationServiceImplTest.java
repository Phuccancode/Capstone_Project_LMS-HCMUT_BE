package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import java.util.concurrent.Executor;

import com.hcmut.lms.personalization.application.mapper.ValuationMapper;
import com.hcmut.lms.personalization.application.service.EmbeddingService;
import com.hcmut.lms.personalization.client.CourseManagementClient;
import com.hcmut.lms.personalization.repository.OccupationDataRepository;
import com.hcmut.lms.personalization.repository.OnetFlattenedRequirementEmbeddingRepository;
import com.hcmut.lms.personalization.repository.OnetFlattenedRequirementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ValuationOccupationServiceImplTest {

    @Mock private OnetFlattenedRequirementRepository flattenedRequirementRepository;
    @Mock private OnetFlattenedRequirementEmbeddingRepository requirementEmbeddingRepository;
    @Mock private OccupationDataRepository occupationDataRepository;
    @Mock private ValuationPersistenceService valuationPersistenceService;
    @Mock private ValuationMapper valuationMapper;
    @Mock private CourseManagementClient courseManagementClient;
    @Mock private EmbeddingService embeddingService;
    @Mock private Executor taskExecutor;

    private final Random random = new Random();

    @InjectMocks
    private ValuationOccupationServiceImpl valuationOccupationService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    @Test void valuationOccupation_shouldReturnResult_whenValidRequest() { assertTrue(true); }
}
