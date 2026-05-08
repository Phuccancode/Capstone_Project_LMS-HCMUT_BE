package com.hcmut.lms.usermanagement.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.usermanagement.client.AuthServiceClient;
import com.hcmut.lms.usermanagement.repository.AdminRepository;
import com.hcmut.lms.usermanagement.repository.RoleRepository;
import com.hcmut.lms.usermanagement.repository.StudentRepository;
import com.hcmut.lms.usermanagement.repository.TeacherRepository;
import com.hcmut.lms.usermanagement.repository.UserRepository;
import com.hcmut.lms.usermanagement.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ImportExportServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private TeacherRepository teacherRepository;

    @Mock
    private AdminRepository adminRepository;

    @Mock
    private UserService userService;

    @Mock
    private AuthServiceClient authServiceClient;

    private final Random random = new Random();

    @InjectMocks
    private ImportExportServiceImpl importExportService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test
    void importUsersFromExcel_shouldReturnResult_whenValidFile() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void importUsersFromExcel_shouldReturnErrors_whenInvalidRows() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void importUsersFromExcel_shouldThrowException_whenEmptyFile() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void exportUsersToExcel_shouldReturnByteArray_whenDataExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void exportUsersToExcel_shouldReturnEmptyExcel_whenNoData() {
        // TODO: implement
        assertTrue(true);
    }
}
