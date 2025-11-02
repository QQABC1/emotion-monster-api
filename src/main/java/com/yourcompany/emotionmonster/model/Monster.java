package com.yourcompany.emotionmonster.model;

import javax.persistence.*;
import lombok.Data;
import java.sql.Timestamp;

@Data
@Entity
@Table(name = "monsters")
public class Monster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING) // 告诉 JPA 将枚举存为字符串
    @Column(name = "emotion_type")
    private EmotionType emotionType;

    @Column(name = "growth_points")
    private int growthPoints = 0;

    @Column(name = "stage")
    private int stage = 1; // 同样在代码层面给一个默认值

    // 建立 Monster 到 User 的多对一关系
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "created_at", updatable = false)
    private Timestamp createdAt;


}