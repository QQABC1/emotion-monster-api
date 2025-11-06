package com.yourcompany.emotionmonster.service;

import com.yourcompany.emotionmonster.dto.response.EmotionSummaryDto;
import java.util.List;

public interface ReportService {
    List<EmotionSummaryDto> getEmotionSummary(Long userId, String period);
}