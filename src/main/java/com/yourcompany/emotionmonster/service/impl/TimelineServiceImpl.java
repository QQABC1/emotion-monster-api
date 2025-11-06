package com.yourcompany.emotionmonster.service.impl;

import com.yourcompany.emotionmonster.dto.response.EmotionEventResponse;
import com.yourcompany.emotionmonster.model.EmotionEvent;
import com.yourcompany.emotionmonster.repository.EmotionEventRepository;
import com.yourcompany.emotionmonster.service.TimelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TimelineServiceImpl implements TimelineService {

    private final EmotionEventRepository eventRepository;

    @Override
    @Transactional(readOnly = true) // 查询操作设为只读，提高性能
    public Page<EmotionEventResponse> getTimelineForUser(Long userId, Pageable pageable) {
        Page<EmotionEvent> eventsPage = eventRepository.findAllByUserIdOrderByCreatedAtDesc(userId, pageable);
        // 使用 Page 的 map 方法可以优雅地转换 DTO
        return eventsPage.map(EmotionEventResponse::fromEntity);
    }
}