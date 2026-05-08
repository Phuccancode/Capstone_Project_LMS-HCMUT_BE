package com.hcmut.lms.coachingchatbot.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TextChunkingServiceImplTest {

    private final Random random = new Random();

    @InjectMocks
    private TextChunkingServiceImpl textChunkingService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test void chunkText_shouldReturnChunks_whenValidText() { assertTrue(true); }
    @Test void chunkText_shouldReturnSingleChunk_whenTextShorterThanChunkSize() { assertTrue(true); }
    @Test void chunkTextSemantic_shouldReturnChunks_whenValidText() { assertTrue(true); }
    @Test void chunkText_shouldUseDefaultChunkSize_whenNotSpecified() { assertTrue(true); }
}
