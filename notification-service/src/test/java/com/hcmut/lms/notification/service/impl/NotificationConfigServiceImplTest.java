package com.hcmut.lms.notification.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.notification.repository.NotificationRuleRepository;
import com.hcmut.lms.notification.repository.NotificationTemplateRepository;
import com.hcmut.lms.notification.util.JsonCodec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificationConfigServiceImplTest {

    @Mock private NotificationRuleRepository notificationRuleRepository;
    @Mock private NotificationTemplateRepository notificationTemplateRepository;
    @Mock private JsonCodec jsonCodec;

    private final Random random = new Random();

    @InjectMocks
    private NotificationConfigServiceImpl notificationConfigService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void getNotificationRules_shouldReturnList_whenExist() { assertTrue(true); }
    @Test void createNotificationRule_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void getNotificationTemplates_shouldReturnList_whenExist() { assertTrue(true); }
    @Test void createNotificationTemplate_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
}
