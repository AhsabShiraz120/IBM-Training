package com.example.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig – disables Spring Security's default form-login
 * and allows all /auth/** requests without authentication.
 *
 * auth-service issues tokens; it does not consume them.
 * All endpoints here are open — callers are anonymous until they
 * receive a JWT and use it at the gateway.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF – REST API uses stateless JWT, no session cookie
            .csrf(AbstractHttpConfigurer::disable)
            // Stateless session – no server-side session is created
            .sessionManagement(sm ->
                    sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // Permit all requests on this service – gateway enforces auth
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }
}
