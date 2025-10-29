package com.yourcompany.emotionmonster.service.impl;

import com.yourcompany.emotionmonster.dto.request.MonsterCreateRequest;
import com.yourcompany.emotionmonster.dto.response.MonsterResponse;
import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.model.Monster;
import com.yourcompany.emotionmonster.model.Task;
import com.yourcompany.emotionmonster.model.User;
import com.yourcompany.emotionmonster.repository.MonsterRepository;
import com.yourcompany.emotionmonster.repository.TaskRepository;
import com.yourcompany.emotionmonster.repository.UserRepository;
import com.yourcompany.emotionmonster.service.MonsterService;
import javax.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;

@Service
@RequiredArgsConstructor // Lombok: 自动注入 final 字段
public class MonsterServiceImpl implements MonsterService {

    private final MonsterRepository monsterRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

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
    public MonsterResponse feedActiveMonster(Long userId, EmotionType emotionType) {
        Monster activeMonster = monsterRepository.findFirstByUserIdOrderByCreatedAtDesc(userId)
                .orElseThrow(() -> new EntityNotFoundException("No active monster found for user: " + userId));

        Task task = taskRepository.findByEmotionType(emotionType)
                .orElseThrow(() -> new EntityNotFoundException("No task found for emotion: " + emotionType));

        int currentPoints = activeMonster.getGrowthPoints();
        activeMonster.setGrowthPoints(currentPoints + task.getRewardPoints());

        Monster updatedMonster = monsterRepository.save(activeMonster);
        return MonsterResponse.fromEntity(updatedMonster);
    }
}