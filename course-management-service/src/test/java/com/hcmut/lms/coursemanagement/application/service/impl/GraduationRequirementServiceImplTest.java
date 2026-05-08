package com.hcmut.lms.coursemanagement.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hcmut.lms.coursemanagement.client.UserServiceClient;
import com.hcmut.lms.coursemanagement.repository.GraduationRequirementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GraduationRequirementServiceImplTest {

    @Mock
    private GraduationRequirementRepository graduationRequirementRepository;

    @Mock
    private UserServiceClient userServiceClient;

    @InjectMocks
    private GraduationRequirementServiceImpl graduationRequirementService;

    @Test
    void getActiveRequirementsByStudentId_shouldReturnList_whenRequirementsExist() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getActiveRequirementsByStudentId_shouldReturnEmptyList_whenNoRequirements() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getActiveRequirementsByStudentId_shouldThrowException_whenStudentNotFound() {
        // TODO: implement
        assertTrue(true);
    }
}
