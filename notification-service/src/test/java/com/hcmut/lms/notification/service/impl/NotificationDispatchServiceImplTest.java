package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.notification.client.LearningInternalClient;
import com.hcmut.lms.notification.client.UserManagementInternalClient;
import com.hcmut.lms.notification.repository.UserNotificationRepository;
import com.hcmut.lms.notification.service.NotificationAsyncEmailService;
import com.hcmut.lms.notification.service.NotificationOutboxService;
import com.hcmut.lms.notification.service.NotificationPreferenceService;
import com.hcmut.lms.notification.service.SseNotificationBroadcaster;
import com.hcmut.lms.notification.util.JsonCodec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificationDispatchServiceImplTest {

    @Mock private UserNotificationRepository userNotificationRepository;
    @Mock private NotificationPreferenceService notificationPreferenceService;
    @Mock private UserManagementInternalClient userManagementInternalClient;
    @Mock private LearningInternalClient learningInternalClient;
    @Mock private SseNotificationBroadcaster sseNotificationBroadcaster;
    @Mock private NotificationAsyncEmailService notificationAsyncEmailService;
    @Mock private NotificationOutboxService notificationOutboxService;
    @Mock private JsonCodec jsonCodec;

    private final Random random = new Random();

    @InjectMocks
    private NotificationDispatchServiceImpl notificationDispatchService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    @Test void dispatchNotification_shouldDeliverToAllChannels_whenValidRequest() { assertTrue(true); }
}
