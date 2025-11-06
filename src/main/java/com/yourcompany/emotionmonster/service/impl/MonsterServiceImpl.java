package com.yourcompany.emotionmonster.service.impl;

import com.yourcompany.emotionmonster.dto.request.MonsterCreateRequest;
import com.yourcompany.emotionmonster.dto.response.FeedResponse;
import com.yourcompany.emotionmonster.dto.response.MonsterResponse;
import com.yourcompany.emotionmonster.model.*;
import com.yourcompany.emotionmonster.repository.MonsterRepository;
import com.yourcompany.emotionmonster.repository.TaskRepository;
import com.yourcompany.emotionmonster.repository.UserRepository;
import com.yourcompany.emotionmonster.service.EventLoggingService;
import com.yourcompany.emotionmonster.service.MonsterService;
import javax.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Objects;

@Service
@RequiredArgsConstructor // Lombok: 自动注入 final 字段
public class MonsterServiceImpl implements MonsterService {

    private static final int EVOLUTION_THRESHOLD = 100;

    private final MonsterRepository monsterRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final EventLoggingService eventLoggingService; // 注入新服务


    @Override
    @Transactional
    public MonsterResponse createMonster(Long userId, MonsterCreateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

        Monster monster = new Monster();
        monster.setUser(user);
        monster.setEmotionType(request.getEmotionType());
        monster.setGrowthPoints(0);
        monster.setCreatedAt(Timestamp.from(Instant.now()));

        Monster savedMonster = monsterRepository.save(monster);

        // --- 新增：记录事件 ---
        eventLoggingService.logEvent(user, EventType.MONSTER_CREATED,
                request.getEmotionType(), "一只新的情绪怪兽诞生了");
        return MonsterResponse.fromEntity(savedMonster);
    }

    @Override
    public MonsterResponse getActiveMonster(Long userId) {
        return monsterRepository.findFirstByUserIdOrderByCreatedAtDesc(userId)
                .map(MonsterResponse::fromEntity)
                .orElse(null); // 如果找不到就返回 null
    }

    @Override
    @Transactional
    public FeedResponse feedActiveMonster(Long userId, EmotionType emotionType) { // <-- 修改返回类型
        Monster activeMonster = monsterRepository.findFirstByUserIdOrderByCreatedAtDesc(userId)
                .orElseThrow(() -> new EntityNotFoundException("No active monster found for user: " + userId));

        Task task = taskRepository.findByEmotionType(emotionType)
                .orElseThrow(() -> new EntityNotFoundException("No task found for emotion: " + emotionType));


        // 计算新的成长值
        int newGrowthPoints = activeMonster.getGrowthPoints() + task.getRewardPoints();

        boolean evolutionTriggered = false; // 初始化进化信号

        // 核心：检查是否达到进化阈值
        if (activeMonster.getStage() == 1 && newGrowthPoints >= EVOLUTION_THRESHOLD) {
            // 触发进化！
            evolutionTriggered = true;

            activeMonster.setStage(activeMonster.getStage() + 1); // 阶段 +1
            activeMonster.setGrowthPoints(0); // 成长值重置为 0
            // 备选方案: activeMonster.setGrowthPoints(newGrowthPoints - EVOLUTION_THRESHOLD); // 保留溢出值
        } else {
            // 普通喂养，未触发进化
            activeMonster.setGrowthPoints(newGrowthPoints);
        }

        Monster updatedMonster = monsterRepository.save(activeMonster);

        // --- 新增：记录事件 ---
        String taskTitle = task.getTitle();
        eventLoggingService.logEvent(activeMonster.getUser(), EventType.TASK_COMPLETED,
                emotionType, taskTitle);

        // 构建并返回新的 FeedResponse 对象
        return new FeedResponse(MonsterResponse.fromEntity(updatedMonster), evolutionTriggered);
    }
}