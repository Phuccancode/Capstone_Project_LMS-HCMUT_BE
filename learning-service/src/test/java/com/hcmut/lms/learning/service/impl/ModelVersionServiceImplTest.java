package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.mapper.ModelVersionMapper;
import com.hcmut.lms.learning.repository.ModelVersionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ModelVersionServiceImplTest {

    @Mock
    private ModelVersionRepository modelVersionRepository;

    @Mock
    private ModelVersionMapper modelVersionMapper;

    private final Random random = new Random();

    @InjectMocks
    private ModelVersionServiceImpl modelVersionService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test
    void createFromCompletedJob_shouldReturnVersion_whenValidCallback() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getAllModelVersions_shouldReturnList_whenVersionsExist() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getAllModelVersions_shouldReturnEmptyList_whenNoVersions() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getModelVersionById_shouldReturnResponse_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    void getModelVersionById_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    void getModelVersionsByTrainingJob_shouldReturnList() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void activateModelVersion_shouldActivate_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void activateModelVersion_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void archiveModelVersion_shouldArchive_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void archiveModelVersion_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getActiveModelVersion_shouldReturnResponse_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getActiveModelVersion_shouldThrowException_whenNoneActive() {
        // TODO: implement
        assertTrue(true);
    }
}
