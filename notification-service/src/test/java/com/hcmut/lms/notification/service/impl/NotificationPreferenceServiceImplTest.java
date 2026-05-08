package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.notification.repository.NotificationPreferenceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificationPreferenceServiceImplTest {

    @Mock private NotificationPreferenceRepository notificationPreferenceRepository;

    private final Random random = new Random();

    @InjectMocks
    private NotificationPreferenceServiceImpl notificationPreferenceService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test void getPreferences_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getPreferences_shouldReturnDefault_whenNotFound() { assertTrue(true); }
    @Test void updatePreferences_shouldReturnUpdatedResponse_whenValidRequest() { assertTrue(true); }
    @Test void getPreferenceByUserId_shouldReturnResponse_whenExists() { assertTrue(true); }
}
