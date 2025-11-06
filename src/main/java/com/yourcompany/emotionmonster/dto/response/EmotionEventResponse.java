package com.yourcompany.emotionmonster.dto.response;

import com.yourcompany.emotionmonster.model.EmotionEvent;
import com.yourcompany.emotionmonster.model.EmotionType;
import com.yourcompany.emotionmonster.model.EventType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmotionEventResponse {
    private Long id;
    private EventType eventType;
    private EmotionType emotionType;
    private String details;
    private Timestamp createdAt;

    // 实体类转 DTO 的静态方法
    public static EmotionEventResponse fromEntity(EmotionEvent event) {
        // 1. 创建 DTO 对象
        EmotionEventResponse response = new EmotionEventResponse();

        // 2. 从实体类复制属性到 DTO（属性名和类型需匹配）
        response.id = event.getId();  // 复制 id
        response.eventType = event.getEventType();  // 复制事件类型
        response.emotionType = event.getEmotionType();  // 复制情感类型
        response.details = event.getDetails();  // 复制详情
        response.createdAt = event.getCreatedAt();  // 复制创建时间

        // 3. 返回转换后的 DTO
        return response;
    }
}