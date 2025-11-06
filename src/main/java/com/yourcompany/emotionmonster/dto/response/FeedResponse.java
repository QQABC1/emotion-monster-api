package com.yourcompany.emotionmonster.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedResponse {
    // 嵌套更新后的怪兽信息
    private MonsterResponse monster;

    // 携带进化信号
    private boolean evolutionTriggered;
}