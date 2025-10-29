package com.yourcompany.emotionmonster.repository;

import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    // 根据情绪类型查找任务
    Optional<Task> findByEmotionType(EmotionType emotionType);
}