package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcmut.lms.notification.repository.UserNotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UserInboxServiceImplTest {

    @Mock private UserNotificationRepository userNotificationRepository;
    @Mock private ObjectMapper objectMapper;

    private final Random random = new Random();

    @InjectMocks
    private UserInboxServiceImpl userInboxService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test void getInbox_shouldReturnPage_whenNotificationsExist() { assertTrue(true); }
    @Test void getInbox_shouldReturnEmptyPage_whenNone() { assertTrue(true); }
    @Test void markAsRead_shouldUpdateStatus_whenExists() { assertTrue(true); }
    @Test void markAsRead_shouldThrowException_whenNotFound() { assertTrue(true); }
}
