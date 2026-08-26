package com.example.auth.service;

import com.example.auth.dto.AuthRequest;
import com.example.auth.dto.AuthResponse;
import com.example.auth.model.User;
import com.example.auth.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * UserService – handles user registration and login business logic.
 * ─────────────────────────────────────────────────────────────────
 *
 * register():
 *   1. Checks username is not already taken.
 *   2. Hashes the password with BCrypt (never stored as plaintext).
 *   3. Persists the new User to H2.
 *   4. Returns success message.
 *
 * login():
 *   1. Looks up the user by username.
 *   2. Verifies the raw password against the stored BCrypt hash.
 *   3. If valid → calls JwtService to mint a signed JWT.
 *   4. Returns AuthResponse containing the token.
 */
@Service
public class UserService {

    private final UserRepository    userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService        jwtService;

    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository  = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService      = jwtService;
    }

    /**
     * Registers a new user.
     *
     * @param request contains username + plaintext password
     * @return confirmation message
     * @throws ResponseStatusException 409 if username already exists
     */
    public String register(AuthRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username already taken");
        }

        String hashedPassword = passwordEncoder.encode(request.getPassword());
        User user = new User(request.getUsername(), hashedPassword, "ROLE_USER");
        userRepository.save(user);

        return "User '" + request.getUsername() + "' registered successfully.";
    }

    /**
     * Authenticates a user and issues a JWT.
     *
     * @param request contains username + plaintext password
     * @return AuthResponse with the signed JWT token
     * @throws ResponseStatusException 401 if credentials are invalid
     */
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        String token = jwtService.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }
}
