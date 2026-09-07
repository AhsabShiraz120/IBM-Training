package com.security.demo.repository;

import com.security.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * JPA repository for User.
 * Spring Data auto-generates the SQL behind findByUsername() at startup.
 *
 * WHY a separate repository?
 * Keeps persistence logic out of the service layer and allows Spring Security
 * to query the DB without raw JDBC – parameterised queries prevent SQL injection.
 */
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
