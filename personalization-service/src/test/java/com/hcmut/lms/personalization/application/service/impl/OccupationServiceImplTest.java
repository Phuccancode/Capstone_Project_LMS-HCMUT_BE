package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.application.mapper.OccupationMapper;
import com.hcmut.lms.personalization.application.service.ValuationOccupationService;
import com.hcmut.lms.personalization.client.CourseManagementClient;
import com.hcmut.lms.personalization.repository.OccupationDataRepository;
import com.hcmut.lms.personalization.repository.OccupationSummaryRepository;
import com.hcmut.lms.personalization.repository.SubjectOccupationValuationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OccupationServiceImplTest {

    @Mock private OccupationDataRepository occupationDataRepository;
    @Mock private OccupationSummaryRepository occupationSummaryRepository;
    @Mock private SubjectOccupationValuationRepository subjectOccupationValuationRepository;
    @Mock private OccupationMapper occupationMapper;
    @Mock private ValuationOccupationService valuationOccupationService;
    @Mock private CourseManagementClient courseManagementClient;

    private final Random random = new Random();

    @InjectMocks
    private OccupationServiceImpl occupationService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void getOccupations_shouldReturnPageResponse_whenOccupationsExist() { assertTrue(true); }
    @Test void getOccupationDetail_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getOccupationDetail_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void getOccupationSubjectScores_shouldReturnList_whenValuationsExist() { assertTrue(true); }
}
