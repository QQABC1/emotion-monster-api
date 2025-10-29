package com.yourcompany.emotionmonster.controller;

import com.yourcompany.emotionmonster.dto.response.TaskResponse;
import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.repository.TaskRepository;
import javax.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskRepository taskRepository;

    // 3. 根据情绪获取任务
    @GetMapping("/suggestion")
    public ResponseEntity<TaskResponse> getTaskSuggestion(@RequestParam EmotionType emotionType) {
        return taskRepository.findByEmotionType(emotionType)
                .map(TaskResponse::fromEntity)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("Task not found for emotion: " + emotionType));
    }
}