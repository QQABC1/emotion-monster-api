package com.yourcompany.emotionmonster.dto.response;

import com.yourcompany.emotionmonster.model.EmotionType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor // 构造函数对于 JPA 查询很重要
public class EmotionSummaryDto {
    private EmotionType emotion;
    private Long count;
}