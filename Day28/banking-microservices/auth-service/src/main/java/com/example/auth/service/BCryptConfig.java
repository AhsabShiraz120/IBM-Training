package com.example.auth.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * BCryptConfig – provides the BCryptPasswordEncoder bean.
 *
 * Kept in a separate @Configuration so it can be imported
 * without circular dependency between UserService and SecurityConfig.
 *
 * BCrypt with default strength (10 rounds) is used to hash passwords
 * before storage and to verify passwords during login.
 */
@Configuration
public class BCryptConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
