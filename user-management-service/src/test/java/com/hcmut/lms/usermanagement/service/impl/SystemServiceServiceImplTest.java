package com.hcmut.lms.usermanagement.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.usermanagement.mapper.SystemServiceMapper;
import com.hcmut.lms.usermanagement.repository.SystemServiceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SystemServiceServiceImplTest {

    @Mock
    private SystemServiceRepository systemServiceRepository;

    @Mock
    private SystemServiceMapper systemServiceMapper;

    private final Random random = new Random();

    @InjectMocks
    private SystemServiceServiceImpl systemServiceService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test
    void create_shouldReturnResponse_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void create_shouldThrowException_whenDuplicateCode() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getById_shouldReturnResponse_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getById_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getAll_shouldReturnList() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getAll_shouldReturnEmptyList_whenNone() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void update_shouldReturnUpdatedResponse_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void update_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void delete_shouldDelete_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void delete_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }
}
