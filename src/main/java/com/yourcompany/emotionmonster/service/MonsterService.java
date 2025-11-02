package com.yourcompany.emotionmonster.service;

import com.yourcompany.emotionmonster.dto.request.MonsterCreateRequest;
import com.yourcompany.emotionmonster.dto.response.FeedResponse;
import com.yourcompany.emotionmonster.dto.response.MonsterResponse;
import com.yourcompany.emotionmonster.model.EmotionType;

public interface MonsterService {
    MonsterResponse createMonster(Long userId, MonsterCreateRequest request);
    MonsterResponse getActiveMonster(Long userId);
    FeedResponse feedActiveMonster(Long userId, EmotionType emotionType);
}
