package com.yourcompany.emotionmonster.controller;
import com.yourcompany.emotionmonster.dto.response.EmotionEventResponse;
import com.yourcompany.emotionmonster.service.TimelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/timeline")
@RequiredArgsConstructor
public class TimelineController {

    private final TimelineService timelineService;
    private static final Long DEFAULT_USER_ID = 1L;

    @GetMapping
    public ResponseEntity<Page<EmotionEventResponse>> getTimeline(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EmotionEventResponse> response = timelineService.getTimelineForUser(DEFAULT_USER_ID, pageable);
        return ResponseEntity.ok(response);
    }
}