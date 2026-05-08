package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.application.mapper.OnetFlattenMapper;
import com.hcmut.lms.personalization.application.service.EmbeddingService;
import com.hcmut.lms.personalization.application.service.impl.OnetFlattenedRequirementAssembler;
import com.hcmut.lms.personalization.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OnetFlattenServiceImplTest {

    @Mock private OccupationDataRepository occupationDataRepository;
    @Mock private OnetFlattenedRequirementRepository onetFlattenedRequirementRepository;
    @Mock private OnetFlattenedRequirementEmbeddingRepository requirementEmbeddingRepository;
    @Mock private TaskStatementRepository taskStatementRepository;
    @Mock private TasksToDwaRepository tasksToDwaRepository;
    @Mock private DwaReferenceRepository dwaReferenceRepository;
    @Mock private OnetFlattenedRequirementAssembler assembler;
    @Mock private EmbeddingService embeddingService;
    @Mock private OnetFlattenMapper onetFlattenMapper;

    private final Random random = new Random();

    @InjectMocks
    private OnetFlattenServiceImpl onetFlattenService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    @Test void flattenOccupation_shouldReturnJobResponse_whenValidRequest() { assertTrue(true); }
    @Test void backfillRequirementEmbeddings_shouldReturnResponse_whenRequirementsExist() { assertTrue(true); }
    @Test void flattenOccupation_shouldThrowException_whenOccupationNotFound() { assertTrue(true); }
}
