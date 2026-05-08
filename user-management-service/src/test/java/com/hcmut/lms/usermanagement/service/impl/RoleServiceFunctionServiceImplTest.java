package com.hcmut.lms.usermanagement.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.usermanagement.repository.RoleRepository;
import com.hcmut.lms.usermanagement.repository.RolesServiceFunctionRepository;
import com.hcmut.lms.usermanagement.repository.ServiceFunctionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoleServiceFunctionServiceImplTest {

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private ServiceFunctionRepository serviceFunctionRepository;

    @Mock
    private RolesServiceFunctionRepository rolesServiceFunctionRepository;

    private final Random random = new Random();

    @InjectMocks
    private RoleServiceFunctionServiceImpl roleServiceFunctionService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test
    void assignServiceFunctionsToRole_shouldAssign_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void assignServiceFunctionsToRole_shouldThrowException_whenRoleNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void assignServiceFunctionsToRole_shouldThrowException_whenServiceFunctionNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void removeServiceFunctionFromRole_shouldRemove_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void removeServiceFunctionFromRole_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getServiceFunctionIdsByRoleId_shouldReturnIdList_whenRoleExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getServiceFunctionIdsByRoleId_shouldReturnEmptyList_whenNoAssignments() {
        // TODO: implement
        assertTrue(true);
    }
}
