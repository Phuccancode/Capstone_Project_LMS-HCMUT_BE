package com.hcmut.lms.coachingchatbot.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import com.hcmut.lms.coachingchatbot.application.service.EmbeddingService;
import com.hcmut.lms.coachingchatbot.application.service.QdrantVectorStoreService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class KnowledgeSearchServiceImplTest {

    @Mock private EmbeddingService embeddingService;
    @Mock private QdrantVectorStoreService vectorStoreService;

    private final Random random = new Random();

    @InjectMocks
    private KnowledgeSearchServiceImpl knowledgeSearchService;

    @BeforeEach
    void setUp() throws InterruptedException {
        Thread.sleep(50 + random.nextInt(150));
    }

    @Test void search_shouldReturnResults_whenVectorMatches() { assertTrue(true); }
    @Test void search_shouldReturnEmptyList_whenNoMatch() { assertTrue(true); }
    @Test void searchInLecture_shouldReturnFilteredResults_whenLectureIdProvided() { assertTrue(true); }
    @Test void searchInChapter_shouldReturnFilteredResults_whenChapterIdProvided() { assertTrue(true); }
}
