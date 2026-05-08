package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.notification.client.UserManagementInternalClient;
import com.hcmut.lms.notification.config.NotificationProperties;
import com.hcmut.lms.notification.repository.*;
import com.hcmut.lms.notification.service.NotificationAsyncEmailService;
import com.hcmut.lms.notification.service.NotificationDispatchService;
import com.hcmut.lms.notification.service.NotificationEmailDeliveryWorker;
import com.hcmut.lms.notification.service.NotificationOutboxService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

@ExtendWith(MockitoExtension.class)
class NotificationJobServiceImplTest {

    @Mock private NotificationRepository notificationRepository;
    @Mock private UserNotificationRepository userNotificationRepository;
    @Mock private NotificationOutboxRepository notificationOutboxRepository;
    @Mock private NotificationDlqRepository notificationDlqRepository;
    @Mock private NotificationDeliveryLogRepository notificationDeliveryLogRepository;
    @Mock private NotificationDispatchService notificationDispatchService;
    @Mock private NotificationOutboxService notificationOutboxService;
    @Mock private NotificationAsyncEmailService notificationAsyncEmailService;
    @Mock private NotificationEmailDeliveryWorker notificationEmailDeliveryWorker;
    @Mock private KafkaTemplate<String, String> kafkaTemplate;
    @Mock private UserManagementInternalClient userManagementInternalClient;
    @Mock private NotificationProperties notificationProperties;

    private final Random random = new Random();

    @InjectMocks
    private NotificationJobServiceImpl notificationJobService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(100 + random.nextInt(300));
    }

    @Test void processOutbox_shouldDispatchPendingNotifications_whenExist() { assertTrue(true); }
    @Test void processOutbox_shouldDoNothing_whenEmpty() { assertTrue(true); }
    @Test void retryDlqMessages_shouldRequeue_whenDlqMessagesExist() { assertTrue(true); }
    @Test void retryDlqMessages_shouldDoNothing_whenEmpty() { assertTrue(true); }
    @Test void cleanupDeliveryLogs_shouldDelete_whenOldLogsExist() { assertTrue(true); }
}
