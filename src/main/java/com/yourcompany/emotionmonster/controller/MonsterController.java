package com.yourcompany.emotionmonster.controller;

import com.yourcompany.emotionmonster.dto.request.MonsterCreateRequest;
import com.yourcompany.emotionmonster.dto.response.FeedResponse;
import com.yourcompany.emotionmonster.dto.response.MonsterResponse;
import com.yourcompany.emotionmonster.service.MonsterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monsters")
@RequiredArgsConstructor
public class MonsterController {

    private final MonsterService monsterService;
    private static final Long DEFAULT_USER_ID = 1L; // MVP: 硬编码用户ID

    // 2. 记录情绪 -> 生成怪兽
    @PostMapping
    public ResponseEntity<MonsterResponse> createMonster(@RequestBody MonsterCreateRequest request) {
        MonsterResponse response = monsterService.createMonster(DEFAULT_USER_ID, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 获取当前活跃的怪兽
    @GetMapping("/active")
    public ResponseEntity<MonsterResponse> getActiveMonster() {
        MonsterResponse response = monsterService.getActiveMonster(DEFAULT_USER_ID);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    // 4. 喂养
    @PostMapping("/feed")
    public ResponseEntity<FeedResponse> feedMonster(@RequestBody MonsterCreateRequest request) { // <-- 修改返回类型
        FeedResponse response = monsterService.feedActiveMonster(DEFAULT_USER_ID, request.getEmotionType());
        return ResponseEntity.ok(response);
    }
}