package com.yourcompany.emotionmonster.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 禁用 CSRF 保护，因为我们是无状态的 API
                .csrf(csrf -> csrf.disable())

                // 2. 配置 CORS
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // 3. 这是最关键的一步：配置请求授权
                .authorizeHttpRequests(auth -> auth
                        // 显式构造 AntPathRequestMatcher 来匹配 /api/** 路径
                        .requestMatchers(new AntPathRequestMatcher("/api/**")).permitAll()
                        // 其他任何请求（比如 Spring Boot Actuator 的端点）则需要认证
                        .anyRequest().authenticated()
                )

                // 4. 设置 Session 管理为无状态，因为我们用不到 Session
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }

    // 专门用户配置 CORS 的 Bean
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // 允许来自前端开发服务器的跨域请求
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173"));
        // 允许所有常见的 HTTP 方法
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // 允许所有请求头
        configuration.setAllowedHeaders(Arrays.asList("*"));
        // 允许凭证（例如 Cookies），虽然我们 MVP 不用，但最好加上
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有路径应用这个 CORS 配置
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}