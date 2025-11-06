package com.yourcompany.emotionmonster.service.impl;
import com.yourcompany.emotionmonster.model.EmotionEvent;
import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.model.EventType;
import com.yourcompany.emotionmonster.model.User;
import com.yourcompany.emotionmonster.repository.EmotionEventRepository;
import com.yourcompany.emotionmonster.service.EventLoggingService;
import lombok.RequiredArgsConstructor;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventLoggingServiceImpl implements EventLoggingService {

    private final EmotionEventRepository eventRepository;

    @Override
    @Async // 将事件记录设为异步，不阻塞主业务流程
    public void logEvent(User user, EventType eventType, EmotionType emotionType, String details) {
        EmotionEvent event = new EmotionEvent();
        event.setUser(user);
        event.setEventType(eventType);
        event.setEmotionType(emotionType);
        event.setDetails(details);

        eventRepository.save(event);
    }
}
