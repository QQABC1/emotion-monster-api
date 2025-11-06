package com.yourcompany.emotionmonster.controller;

import com.yourcompany.emotionmonster.dto.response.EmotionSummaryDto;
import com.yourcompany.emotionmonster.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;
    private static final Long DEFAULT_USER_ID = 1L;

    @GetMapping("/emotion-summary")
    public ResponseEntity<List<EmotionSummaryDto>> getEmotionSummary(
            @RequestParam(defaultValue = "weekly") String period) {
        List<EmotionSummaryDto> summary = reportService.getEmotionSummary(DEFAULT_USER_ID, period);
        return ResponseEntity.ok(summary);
    }
}