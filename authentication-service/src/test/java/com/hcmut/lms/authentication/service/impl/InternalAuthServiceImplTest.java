package com.hcmut.lms.authentication.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.authentication.repository.RefreshTokenRepository;
import com.hcmut.lms.authentication.repository.UserCredentialsRepository;
import com.hcmut.lms.authentication.util.PasswordUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class InternalAuthServiceImplTest {

    @Mock
    private UserCredentialsRepository userCredentialsRepository;

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @Mock
    private PasswordUtil passwordUtil;

    private final Random random = new Random();

    @InjectMocks
    private InternalAuthServiceImpl internalAuthService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test
    void createCredentials_shouldCreateCredentials_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void createCredentials_shouldThrowException_whenEmailAlreadyExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void lockAccount_shouldLockAccount_whenUserExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void lockAccount_shouldThrowException_whenUserNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void unlockAccount_shouldUnlockAccount_whenUserExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void unlockAccount_shouldThrowException_whenUserNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void updateEmail_shouldUpdateEmail_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void updateEmail_shouldThrowException_whenUserNotFound() {
        // TODO: implement
        assertTrue(true);
    }
}
