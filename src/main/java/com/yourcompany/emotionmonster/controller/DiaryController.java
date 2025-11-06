package com.yourcompany.emotionmonster.controller;

import com.yourcompany.emotionmonster.dto.request.CreateDiaryRequest;
import com.yourcompany.emotionmonster.dto.response.EmotionEventResponse;
import com.yourcompany.emotionmonster.service.DiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diary")
@RequiredArgsConstructor
public class DiaryController {

    private final DiaryService diaryService;
    private static final Long DEFAULT_USER_ID = 1L; // MVP: Hardcode user ID

    @PostMapping
    public ResponseEntity<Void> createDiary(@RequestBody CreateDiaryRequest request) {
        diaryService.createDiaryEntry(DEFAULT_USER_ID, request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}