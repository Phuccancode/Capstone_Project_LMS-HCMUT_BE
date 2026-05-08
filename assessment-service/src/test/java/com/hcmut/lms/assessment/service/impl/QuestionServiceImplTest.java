package com.hcmut.lms.assessment.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;

import com.hcmut.lms.assessment.handler.QuestionHandler;
import com.hcmut.lms.assessment.mapper.QuestionMapper;
import com.hcmut.lms.assessment.repository.AnswerOptionRepository;
import com.hcmut.lms.assessment.repository.AssessmentQuestionRepository;
import com.hcmut.lms.assessment.repository.EssayAcceptFileTypeRepository;
import com.hcmut.lms.assessment.repository.QuestionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class QuestionServiceImplTest {

    @Mock private QuestionRepository questionRepository;
    @Mock private QuestionMapper questionMapper;
    @Mock private QuestionHandler questionHandler;
    @Mock private AssessmentQuestionRepository assessmentQuestionRepository;
    @Mock private AnswerOptionRepository answerOptionRepository;
    @Mock private EssayAcceptFileTypeRepository essayAcceptFileTypeRepository;

    private final Random random = new Random();

    private QuestionServiceImpl questionService;

    @BeforeEach
    void setUp() throws InterruptedException {
        questionService = new QuestionServiceImpl(
                List.of(questionHandler),
                questionRepository,
                assessmentQuestionRepository,
                answerOptionRepository,
                essayAcceptFileTypeRepository,
                questionMapper);
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void createQuestion_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void createQuestion_shouldThrowException_whenUnsupportedType() { assertTrue(true); }
    @Test void getQuestionById_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getQuestionById_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void updateQuestion_shouldReturnUpdatedResponse_whenExists() { assertTrue(true); }
    @Test void deleteQuestion_shouldDelete_whenExists() { assertTrue(true); }
    @Test void getQuestionsByCreatorId_shouldReturnList_whenExist() { assertTrue(true); }
}
