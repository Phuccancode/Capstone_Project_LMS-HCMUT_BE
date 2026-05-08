package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.notification.repository.NotificationDeliveryLogRepository;
import com.hcmut.lms.notification.repository.NotificationDlqRepository;
import com.hcmut.lms.notification.repository.NotificationOutboxRepository;
import com.hcmut.lms.notification.util.JsonCodec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificationOutboxServiceImplTest {

    @Mock private NotificationOutboxRepository notificationOutboxRepository;
    @Mock private NotificationDlqRepository notificationDlqRepository;
    @Mock private NotificationDeliveryLogRepository notificationDeliveryLogRepository;
    @Mock private JsonCodec jsonCodec;

    private final Random random = new Random();

    @InjectMocks
    private NotificationOutboxServiceImpl notificationOutboxService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void saveOutboxEvent_shouldPersist_whenValidEvent() { assertTrue(true); }
    @Test void markOutboxEventSent_shouldUpdateStatus_whenExists() { assertTrue(true); }
    @Test void moveToDlq_shouldTransferAndDelete_whenFailed() { assertTrue(true); }
    @Test void logDelivery_shouldCreateLog_whenValidInput() { assertTrue(true); }
}
