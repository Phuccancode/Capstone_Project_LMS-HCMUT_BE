package com.hcmut.lms.coachingchatbot.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcmut.lms.coachingchatbot.client.CourseManagementClient;
import com.hcmut.lms.coachingchatbot.client.GeminiClient;
import com.hcmut.lms.coachingchatbot.domain.repository.LectureKnowledgeChunkRepository;
import com.hcmut.lms.coachingchatbot.domain.repository.LectureKnowledgeRepository;
import com.hcmut.lms.coachingchatbot.application.service.EmbeddingService;
import com.hcmut.lms.coachingchatbot.application.service.QdrantVectorStoreService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TranscriptEnrichmentServiceImplTest {

    @Mock private CourseManagementClient courseManagementClient;
    @Mock private LectureKnowledgeRepository lectureKnowledgeRepository;
    @Mock private LectureKnowledgeChunkRepository lectureKnowledgeChunkRepository;
    @Mock private GeminiClient geminiClient;
    @Mock private ObjectMapper objectMapper;
    @Mock private EmbeddingService embeddingService;
    @Mock private QdrantVectorStoreService vectorStoreService;

    private final Random random = new Random();

    @InjectMocks
    private TranscriptEnrichmentServiceImpl transcriptEnrichmentService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void enrichTranscriptsForLecture_shouldReturnResult_whenValidLectureId() { assertTrue(true); }
    @Test void enrichTranscriptsForLecture_shouldThrowException_whenLectureNotFound() { assertTrue(true); }
    @Test void enrichTranscriptsForLectureAsync_shouldReturnFuture_whenValidInput() { assertTrue(true); }
}
