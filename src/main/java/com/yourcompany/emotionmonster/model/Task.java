package com.yourcompany.emotionmonster.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "emotion_type")
    private EmotionType emotionType;

    private String title;
    private String description;

    @Column(name = "reward_points")
    private int rewardPoints;
}