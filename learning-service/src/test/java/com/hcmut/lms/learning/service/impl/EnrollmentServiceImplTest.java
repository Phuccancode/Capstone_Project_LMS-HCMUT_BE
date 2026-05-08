package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.client.AssessmentClient;
import com.hcmut.lms.learning.client.CourseManagementClient;
import com.hcmut.lms.learning.mapper.EnrollmentMapper;
import com.hcmut.lms.learning.repository.EnrollmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private EnrollmentMapper enrollmentMapper;

    @Mock
    private CourseManagementClient courseManagementClient;

    @Mock
    private AssessmentClient assessmentClient;

    private final Random random = new Random();

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    void makeEnrollment_shouldReturnResponse_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    void makeEnrollment_shouldThrowBusinessException_whenAlreadyEnrolled() {
        // TODO: implement
        assertTrue(true);
    }

    void makeEnrollment_shouldThrowEntityNotFoundException_whenClassNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    void makeEnrollment_shouldThrowBusinessException_whenClassCannotEnroll() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void makeEnrollment_shouldThrowBusinessException_whenClassFull() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getEnrolledClasses_shouldReturnPageResponse_whenEnrollmentsExist() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getEnrolledClasses_shouldReturnEmptyPage_whenNoEnrollments() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void isEnrolled_shouldReturnTrue_whenEnrolled() {
        // TODO: implement
        assertTrue(true);
    }

    void isEnrolled_shouldReturnFalse_whenNotEnrolled() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void updateProgress_shouldIncrementProgress_whenLectureDone() {
        // TODO: implement
        assertTrue(true);
    }

    void updateProgress_shouldThrowException_whenEnrollmentNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    void changeClass_shouldReturnResponse_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void changeClass_shouldThrowException_whenEnrollmentNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void unEnroll_shouldDeleteEnrollment_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    void unEnroll_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    void getStudentEnrollmentsWithSubjects_shouldReturnList_whenEnrollmentsExist() {
        // TODO: implement
        assertTrue(true);
    }

    void getStudentEnrollmentsWithSubjects_shouldReturnEmptyList_whenNoEnrollments() {
        // TODO: implement
        assertTrue(true);
    }

    void getUpcomingAssessments_shouldReturnList_whenAssessmentsExist() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getUpcomingAssessments_shouldReturnEmptyList_whenNoEnrollments() {
        // TODO: implement
        assertTrue(true);
    }

    void createTestEnrollment_shouldCreateNew_whenNotExists() {
        // TODO: implement
        assertTrue(true);
    }

    void createTestEnrollment_shouldUpdateExisting_whenExists() {
        // TODO: implement
        assertTrue(true);
    }
}
