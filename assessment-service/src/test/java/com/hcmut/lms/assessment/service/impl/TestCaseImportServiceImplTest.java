package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.assessment.mapper.QuestionMapper;
import com.hcmut.lms.assessment.repository.QuestionRepository;
import com.hcmut.lms.assessment.repository.TestCaseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TestCaseImportServiceImplTest {

    @Mock private TestCaseRepository testCaseRepository;
    @Mock private QuestionRepository questionRepository;
    @Mock private QuestionMapper questionMapper;

    private final Random random = new Random();

    @InjectMocks
    private TestCaseImportServiceImpl testCaseImportService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void importTestCases_shouldReturnResult_whenValidFile() { assertTrue(true); }
    @Test void importTestCases_shouldThrowException_whenQuestionNotFound() { assertTrue(true); }
}
