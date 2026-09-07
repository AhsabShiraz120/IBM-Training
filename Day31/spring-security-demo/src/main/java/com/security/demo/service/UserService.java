package com.security.demo.service;

import com.security.demo.model.User;
import com.security.demo.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Step 5 + Step 7 – UserService.
 *
 * WHY two responsibilities here?
 *  1. UserDetailsService  → Spring Security calls loadUserByUsername() during
 *     the authentication flow; we bridge our User entity to Spring's UserDetails.
 *  2. registerUser()      → hashes the raw password with BCrypt before saving.
 *     Passwords are NEVER stored in plain text (OWASP A02).
 *
 * PasswordEncoder is injected (not newed up) so Spring Security can manage
 * the BCryptPasswordEncoder singleton defined in SecurityConfig.
 */
@Service
public class UserService implements UserDetailsService {

    private final UserRepository  userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository  = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ── Called by Spring Security during login ────────────────────────────────
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole()))
        );
    }

    // ── Register a new user (password gets BCrypt-hashed before save) ─────────
    public User registerUser(String username, String rawPassword, String role) {
        String hashed = passwordEncoder.encode(rawPassword);  // BCrypt hash
        return userRepository.save(new User(username, hashed, role));
    }
}
