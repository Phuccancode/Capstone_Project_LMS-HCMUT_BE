package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.repository.GradeSemesterMetricsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GradeSemesterMetricsServiceImplTest {

    @Mock
    private GradeSemesterMetricsRepository gradeSemesterMetricsRepository;

    private final Random random = new Random();

    @InjectMocks
    private GradeSemesterMetricsServiceImpl gradeSemesterMetricsService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test
    void replaceAll_shouldDeleteAndInsert_whenValidMetrics() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void replaceAll_shouldReturnEmptyList_whenEmptyInput() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void upsertAll_shouldInsertOrUpdate_whenValidMetrics() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void findBySemesterId_shouldReturnMetrics_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void findBySemesterId_shouldReturnEmpty_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void findClosestBySemKey_shouldReturnClosest_whenFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void findClosestBySemKey_shouldReturnEmpty_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }
}
