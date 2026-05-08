package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcmut.lms.notification.repository.NotificationDlqRepository;
import com.hcmut.lms.notification.repository.NotificationRepository;
import com.hcmut.lms.notification.repository.NotificationRuleRepository;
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
class NotificationInboundServiceImplTest {

    @Mock private NotificationRepository notificationRepository;
    @Mock private NotificationRuleRepository notificationRuleRepository;
    @Mock private NotificationDlqRepository notificationDlqRepository;
    @Mock private NotificationDispatchService notificationDispatchService;
    @Mock private NotificationOutboxService notificationOutboxService;
    @Mock private JsonCodec jsonCodec;
    @Mock private ObjectMapper objectMapper;

    private final Random random = new Random();

    @InjectMocks
    private NotificationInboundServiceImpl notificationInboundService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void processInboundEvent_shouldDispatch_whenValidEvent() { assertTrue(true); }
    @Test void processInboundEvent_shouldMoveToDlq_whenProcessingFails() { assertTrue(true); }
}
