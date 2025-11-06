package com.yourcompany.emotionmonster.repository;

import com.yourcompany.emotionmonster.dto.response.EmotionSummaryDto;
import com.yourcompany.emotionmonster.model.EmotionEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Timestamp;
import java.util.List;

public interface EmotionEventRepository extends JpaRepository<EmotionEvent, Long> {
    Page<EmotionEvent> findAllByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    @Query("SELECT new com.yourcompany.emotionmonster.dto.response.EmotionSummaryDto(e.emotionType, COUNT(e)) " +
            "FROM EmotionEvent e " +
            "WHERE e.user.id = :userId AND e.createdAt BETWEEN :startDate AND :endDate " +
            "GROUP BY e.emotionType")
    List<EmotionSummaryDto> getEmotionSummary(
            @Param("userId") Long userId,             // <--- 2. 绑定 :userId
            @Param("startDate") Timestamp startDate,  // <--- 3. 绑定 :startDate
            @Param("endDate") Timestamp endDate);       // <--- 4. 绑定 :endDate
}
