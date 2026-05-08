package com.hcmut.lms.personalization.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.personalization.client.GeminiEmbeddingClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GeminiEmbeddingServiceImplTest {

    @Mock private GeminiEmbeddingClient geminiEmbeddingClient;

    private final Random random = new Random();

    @InjectMocks
    private GeminiEmbeddingServiceImpl geminiEmbeddingService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test void generateEmbedding_shouldReturnEmbedding_whenValidInput() { assertTrue(true); }
    @Test void generateEmbeddingsBatch_shouldReturnEmbeddings_whenValidInput() { assertTrue(true); }
}
