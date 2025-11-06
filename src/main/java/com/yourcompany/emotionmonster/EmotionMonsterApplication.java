package com.yourcompany.emotionmonster;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class EmotionMonsterApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmotionMonsterApplication.class, args);
    }
}