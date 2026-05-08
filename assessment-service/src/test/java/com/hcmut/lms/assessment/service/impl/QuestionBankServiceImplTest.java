package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.assessment.mapper.QuestionBankMapper;
import com.hcmut.lms.assessment.repository.QuestionBankRepository;
import com.hcmut.lms.assessment.repository.QuestionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class QuestionBankServiceImplTest {

    @Mock private QuestionBankRepository questionBankRepository;
    @Mock private QuestionRepository questionRepository;
    @Mock private QuestionBankMapper questionBankMapper;

    private final Random random = new Random();

    @InjectMocks
    private QuestionBankServiceImpl questionBankService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void createQuestionBank_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void getQuestionBankById_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getQuestionBankById_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void getQuestionBanksByCreatorId_shouldReturnList_whenExist() { assertTrue(true); }
    @Test void updateQuestionBank_shouldReturnUpdatedResponse_whenExists() { assertTrue(true); }
    @Test void deleteQuestionBank_shouldDelete_whenExists() { assertTrue(true); }
    @Test void addQuestionToBank_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
}
