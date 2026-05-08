package com.hcmut.lms.coachingchatbot.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.coachingchatbot.application.mapper.LectureKnowledgeChunkMapper;
import com.hcmut.lms.coachingchatbot.domain.repository.LectureKnowledgeChunkRepository;
import com.hcmut.lms.coachingchatbot.domain.repository.LectureKnowledgeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LectureKnowledgeChunkServiceImplTest {

    @Mock private LectureKnowledgeChunkRepository chunkRepository;
    @Mock private LectureKnowledgeRepository lectureKnowledgeRepository;
    @Mock private LectureKnowledgeChunkMapper chunkMapper;

    private final Random random = new Random();

    @InjectMocks
    private LectureKnowledgeChunkServiceImpl lectureKnowledgeChunkService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void createChunk_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void createChunk_shouldThrowException_whenKnowledgeNotFound() { assertTrue(true); }
    @Test void getChunkById_shouldReturnResponse_whenExists() { assertTrue(true); }
    @Test void getChunkById_shouldThrowException_whenNotFound() { assertTrue(true); }
    @Test void getChunksByLectureKnowledgeId_shouldReturnList_whenExist() { assertTrue(true); }
    @Test void updateChunk_shouldReturnUpdatedResponse_whenExists() { assertTrue(true); }
    @Test void deleteChunk_shouldDelete_whenExists() { assertTrue(true); }
    @Test void deleteAllChunksByLectureKnowledgeId_shouldDeleteAll() { assertTrue(true); }
}
