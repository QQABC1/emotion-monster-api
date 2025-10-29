package com.yourcompany.emotionmonster.dto.response;

import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.model.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    private String title;
    private String description;
    private int rewardPoints;

    public static TaskResponse fromEntity(Task task) {
        return new TaskResponse(
                task.getTitle(),
                task.getDescription(),
                task.getRewardPoints()
        );
    }
}