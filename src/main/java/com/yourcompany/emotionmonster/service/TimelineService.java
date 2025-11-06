package com.yourcompany.emotionmonster.service;

import com.yourcompany.emotionmonster.dto.response.EmotionEventResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TimelineService {
    Page<EmotionEventResponse> getTimelineForUser(Long userId, Pageable pageable);
}