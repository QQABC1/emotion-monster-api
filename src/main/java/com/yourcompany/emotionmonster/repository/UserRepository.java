package com.yourcompany.emotionmonster.repository;

import com.yourcompany.emotionmonster.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}