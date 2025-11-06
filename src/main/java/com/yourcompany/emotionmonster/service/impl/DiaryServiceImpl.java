package com.yourcompany.emotionmonster.service.impl;

import com.yourcompany.emotionmonster.dto.request.CreateDiaryRequest;
import com.yourcompany.emotionmonster.dto.response.EmotionEventResponse;
import com.yourcompany.emotionmonster.model.EmotionEvent;
import com.yourcompany.emotionmonster.model.EventType;
import com.yourcompany.emotionmonster.model.User;
import com.yourcompany.emotionmonster.repository.EmotionEventRepository;
import com.yourcompany.emotionmonster.repository.UserRepository;
import com.yourcompany.emotionmonster.service.DiaryService;
import javax.persistence.EntityNotFoundException;

import com.yourcompany.emotionmonster.service.EventLoggingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DiaryServiceImpl implements DiaryService {

    private final EventLoggingService eventLoggingService;
    private final UserRepository userRepository;

    @Override
    public EmotionEventResponse createDiaryEntry(Long userId, CreateDiaryRequest request) { // 返回值类型也变了
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        // --- 核心改变：不再操作 Repository，而是直接记录事件 ---
        eventLoggingService.logEvent(user, EventType.DIARY_WRITTEN,
                request.getEmotionType(), request.getContent());

        // 因为是异步的，我们不能立即返回保存后的实体。
        // 所以我们直接返回一个模拟的 Response，或者返回 void。
        // 返回 void 更好，让 Controller 返回 HttpStatus.ACCEPTED (202)
        return null; // 或者修改接口返回 void
    }


}