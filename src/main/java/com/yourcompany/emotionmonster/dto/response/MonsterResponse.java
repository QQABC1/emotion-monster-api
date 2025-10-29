package com.yourcompany.emotionmonster.dto.response;

import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.model.Monster;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonsterResponse {
    private Long id;
    private EmotionType emotionType;
    private int growthPoints;

    // 一个方便的静态工厂方法，用于从实体转换
    public static MonsterResponse fromEntity(Monster monster) {
        return new MonsterResponse(
                monster.getId(),
                monster.getEmotionType(),
                monster.getGrowthPoints()
        );
    }
}