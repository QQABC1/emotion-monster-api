package com.yourcompany.emotionmonster.dto.request;

import com.yourcompany.emotionmonster.model.EmotionType;
import lombok.Data;

@Data
public class MonsterCreateRequest {
    private EmotionType emotionType;
}