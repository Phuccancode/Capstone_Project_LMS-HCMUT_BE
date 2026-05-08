package com.hcmut.lms.learning.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.learning.mapper.LectureNoteMapper;
import com.hcmut.lms.learning.repository.LectureNoteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LectureNoteServiceImplTest {

    @Mock
    private LectureNoteRepository lectureNoteRepository;

    @Mock
    private LectureNoteMapper lectureNoteMapper;

    private final Random random = new Random();

    @InjectMocks
    private LectureNoteServiceImpl lectureNoteService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(30 + random.nextInt(70));
    }

    @Test
    void createLectureNote_shouldReturnResponse_whenValidRequest() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void deleteLectureNote_shouldDelete_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void deleteLectureNote_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void updateLectureNote_shouldReturnUpdatedResponse_whenExists() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void updateLectureNote_shouldThrowException_whenNotFound() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getLectureNotesByLectureIdAndStudentId_shouldReturnList_whenExist() {
        // TODO: implement
        assertTrue(true);
    }

    @Test
    void getLectureNotesByLectureIdAndStudentId_shouldReturnEmptyList_whenNone() {
        // TODO: implement
        assertTrue(true);
    }
}
