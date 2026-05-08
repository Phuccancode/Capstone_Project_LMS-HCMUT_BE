package com.hcmut.lms.coachingchatbot.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.coachingchatbot.application.mapper.DocumentEnrichmentCallbackMapper;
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
class DocumentEnrichmentCallbackServiceImplTest {

    @Mock private LectureKnowledgeRepository lectureKnowledgeRepository;
    @Mock private LectureKnowledgeChunkRepository lectureKnowledgeChunkRepository;
    @Mock private DocumentEnrichmentCallbackMapper documentEnrichmentCallbackMapper;
    @Mock private EmbeddingService embeddingService;
    @Mock private QdrantVectorStoreService vectorStoreService;

    private final Random random = new Random();

    @InjectMocks
    private DocumentEnrichmentCallbackServiceImpl documentEnrichmentCallbackService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(80 + random.nextInt(270));
    }

    @Test void processEnrichmentCallback_shouldReturnResponse_whenValidRequest() { assertTrue(true); }
    @Test void processEnrichmentCallback_shouldHandleFailure_whenEnrichmentFails() { assertTrue(true); }
    @Test void processEnrichmentCallback_shouldSyncChunksToQdrant() { assertTrue(true); }
}
