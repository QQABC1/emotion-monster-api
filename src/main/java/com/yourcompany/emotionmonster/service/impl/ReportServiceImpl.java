package com.yourcompany.emotionmonster.service.impl;

import com.yourcompany.emotionmonster.dto.response.EmotionSummaryDto;
import com.yourcompany.emotionmonster.repository.EmotionEventRepository;
import com.yourcompany.emotionmonster.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final EmotionEventRepository eventRepository;

    @Override
    public List<EmotionSummaryDto> getEmotionSummary(Long userId, String period) {
        Instant now = Instant.now();
        Instant startInstant;

        // 根据 period 参数计算开始时间
        switch (period.toLowerCase()) {
            case "weekly":
                startInstant = now.minus(7, ChronoUnit.DAYS);
                break;
            case "monthly":
                startInstant = now.minus(30, ChronoUnit.DAYS);
                break;
            default:
                // 默认返回本周数据
                startInstant = now.minus(7, ChronoUnit.DAYS);
        }

        Timestamp startDate = Timestamp.from(startInstant);
        Timestamp endDate = Timestamp.from(now);

        return eventRepository.getEmotionSummary(userId, startDate, endDate);
    }
}