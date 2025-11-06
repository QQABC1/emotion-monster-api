package com.yourcompany.emotionmonster.service;

import com.yourcompany.emotionmonster.dto.request.CreateDiaryRequest;
import com.yourcompany.emotionmonster.dto.response.EmotionEventResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DiaryService {
    EmotionEventResponse createDiaryEntry(Long userId, CreateDiaryRequest request);

}