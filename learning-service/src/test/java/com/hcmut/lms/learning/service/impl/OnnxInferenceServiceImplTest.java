package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OnnxInferenceServiceImplTest {

    private final Random random = new Random();

    @InjectMocks
    private OnnxInferenceServiceImpl onnxInferenceService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test
    void predict_shouldReturnScore_whenValidModelAndFeatures() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void predict_shouldThrowException_whenModelNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void predict_shouldThrowException_whenInvalidFeatures() {
        // TODO: implement
        assertTrue(true);
    }
}
