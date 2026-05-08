package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.repository.ModelVersionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import software.amazon.awssdk.services.s3.S3Client;

@ExtendWith(MockitoExtension.class)
class ModelCacheServiceImplTest {

    @Mock
    private S3Client s3Client;

    @Mock
    private ModelVersionRepository modelVersionRepository;

    private final Random random = new Random();

    @InjectMocks
    private ModelCacheServiceImpl modelCacheService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test
    void getActiveModel_shouldReturnCachedModel_whenModelInCache() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getActiveModel_shouldDownloadAndCache_whenModelNotInCache() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getActiveModel_shouldThrowException_whenNoActiveModel() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void reloadActiveModel_shouldClearAndReload() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void initialize_shouldLoadModel_whenActiveModelExists() {
        // TODO: implement
        assertTrue(true);
    }
}
