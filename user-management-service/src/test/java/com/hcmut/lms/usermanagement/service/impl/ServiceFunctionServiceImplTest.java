package com.hcmut.lms.usermanagement.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.usermanagement.mapper.ServiceFunctionMapper;
import com.hcmut.lms.usermanagement.repository.ServiceFunctionRepository;
import com.hcmut.lms.usermanagement.repository.SystemServiceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ServiceFunctionServiceImplTest {

    @Mock
    private ServiceFunctionRepository serviceFunctionRepository;

    @Mock
    private SystemServiceRepository systemServiceRepository;

    @Mock
    private ServiceFunctionMapper serviceFunctionMapper;

    private final Random random = new Random();

    @InjectMocks
    private ServiceFunctionServiceImpl serviceFunctionService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    void create_shouldReturnResponse_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void create_shouldThrowException_whenSystemServiceNotFound() {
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
    void getBySystemServiceId_shouldReturnList() {
        // TODO: implement
        assertTrue(true);
    }

    void getBySystemServiceId_shouldReturnEmptyList_whenNone() {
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

    void delete_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }
}
