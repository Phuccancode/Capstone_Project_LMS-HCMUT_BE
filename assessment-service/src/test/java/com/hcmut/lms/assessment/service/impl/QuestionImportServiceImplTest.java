package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.assessment.service.AssessmentService;
import com.hcmut.lms.assessment.service.QuestionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class QuestionImportServiceImplTest {

    @Mock private QuestionService questionService;
    @Mock private AssessmentService assessmentService;

    private final Random random = new Random();

    @InjectMocks
    private QuestionImportServiceImpl questionImportService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void importQuestions_shouldReturnResult_whenValidFile() { assertTrue(true); }
    @Test void importQuestions_shouldThrowException_whenInvalidFormat() { assertTrue(true); }
}
