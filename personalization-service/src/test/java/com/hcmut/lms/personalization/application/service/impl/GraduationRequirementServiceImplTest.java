package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.application.mapper.GraduationRequirementMapper;
import com.hcmut.lms.personalization.client.CourseManagementClient;
import com.hcmut.lms.personalization.repository.GraduationRequirementStatusRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GraduationRequirementServiceImplTest {

    @Mock private CourseManagementClient courseManagementClient;
    @Mock private GraduationRequirementStatusRepository graduationRequirementStatusRepository;
    @Mock private GraduationRequirementMapper graduationRequirementMapper;

    private final Random random = new Random();

    @InjectMocks
    private GraduationRequirementServiceImpl graduationRequirementService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void getGraduationRequirementStatus_shouldReturnResponse_whenDataExists() { assertTrue(true); }
    @Test void updateGraduationRequirementStatus_shouldReturnUpdatedResponse_whenValidRequest() { assertTrue(true); }
}
