package com.yourcompany.emotionmonster.service;

import com.yourcompany.emotionmonster.model.*;

public interface EventLoggingService {
    void logEvent(User user, EventType eventType, EmotionType emotionType, String details);
}