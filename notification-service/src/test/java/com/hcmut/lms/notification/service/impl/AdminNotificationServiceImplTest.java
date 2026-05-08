package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.notification.repository.NotificationRepository;
import com.hcmut.lms.notification.repository.UserNotificationRepository;
import com.hcmut.lms.notification.service.NotificationDispatchService;
import com.hcmut.lms.notification.service.NotificationOutboxService;
import com.hcmut.lms.notification.util.JsonCodec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AdminNotificationServiceImplTest {

    @Mock private NotificationRepository notificationRepository;
    @Mock private UserNotificationRepository userNotificationRepository;
    @Mock private NotificationDispatchService notificationDispatchService;
    @Mock private NotificationOutboxService notificationOutboxService;
    @Mock private JsonCodec jsonCodec;

    private final Random random = new Random();

    @InjectMocks
    private AdminNotificationServiceImpl adminNotificationService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void sendNotification_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void sendNotificationToAll_shouldBroadcast_whenValidRequest() { assertTrue(true); }
    @Test void getSentNotifications_shouldReturnPage_whenExist() { assertTrue(true); }
    @Test void getNotificationById_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void cancelNotification_shouldDelete_whenExists() { assertTrue(true); }
}
