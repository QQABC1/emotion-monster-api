package com.yourcompany.emotionmonster.repository;

import com.yourcompany.emotionmonster.model.Monster;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MonsterRepository extends JpaRepository<Monster, Long> {
    // 根据用户ID，按创建时间降序查找最新的一个怪兽
    Optional<Monster> findFirstByUserIdOrderByCreatedAtDesc(Long userId);
}