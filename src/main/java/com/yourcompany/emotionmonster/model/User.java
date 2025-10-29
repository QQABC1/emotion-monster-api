package com.yourcompany.emotionmonster.model;

import lombok.Data;

import javax.persistence.*;
import java.util.List;

@Data // Lombok 注解，自动生成 Getters, Setters, toString 等
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    // 建立 User 到 Monster 的一对多关系
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Monster> monsters;
}