package com.security.demo.config;

import com.security.demo.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Step 3 – Security Configuration.
 *
 * WHY each decision:
 *
 *  csrf().disable()
 *    REST APIs are stateless (no browser cookies carrying the session),
 *    so CSRF tokens add no value here.  For a traditional form-based app
 *    you would KEEP CSRF enabled.
 *
 *  cors(withDefaults())
 *    Allows browsers running on a different origin (e.g. a React front-end
 *    on :3000) to call our API.  Cross-Origin Resource Sharing is required
 *    for modern SPA → API architectures.
 *
 *  requestMatchers("/api/public/**").permitAll()
 *    Public endpoints need no credentials – returning a 401 would break them.
 *
 *  requestMatchers("/api/admin/**").hasRole("ADMIN")
 *    Role-Based Access Control (RBAC) – even an authenticated user without
 *    ROLE_ADMIN gets a 403 Forbidden (OWASP A01 – Broken Access Control).
 *
 *  anyRequest().authenticated()
 *    Fail-secure default: every other endpoint requires a valid login.
 *
 *  BCryptPasswordEncoder
 *    BCrypt is an adaptive, slow hashing function – it resists brute-force
 *    and rainbow-table attacks (OWASP A02 – Cryptographic Failures).
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // @Lazy breaks the circular dependency:
    // SecurityConfig → UserService → PasswordEncoder (bean in SecurityConfig)
    private final UserService userService;

    public SecurityConfig(@Lazy UserService userService) {
        this.userService = userService;
    }

    // ── 1. Password encoder bean (BCrypt) ─────────────────────────────────────
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ── 2. Private helper – builds the DaoAuthenticationProvider.
    //    NOT a @Bean – avoids Spring Boot auto-wiring it into a second
    //    global AuthenticationManager which conflicts with our explicit one below.
    private DaoAuthenticationProvider buildAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // ── 3. AuthenticationManager bean – used by /api/login in the controller.
    //    ProviderManager wraps exactly our provider; nothing else interferes.
    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(buildAuthProvider());
    }

    // ── 4. The Security Filter Chain – core of Spring Security ───────────────
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Stateless REST API → no CSRF needed
            .csrf(csrf -> csrf.disable())

            // Allow cross-origin requests (SPA front-ends on a different port)
            .cors(Customizer.withDefaults())

            // Tell the filter chain which provider to use for form/Basic auth
            .authenticationProvider(buildAuthProvider())

            // URL-level access rules
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()      // open
                .requestMatchers("/api/login").permitAll()          // must be open – can't auth to login!
                .requestMatchers("/api/register").permitAll()       // must be open – no token yet
                .requestMatchers("/api/admin/**").hasRole("ADMIN")  // RBAC
                .anyRequest().authenticated()                        // default: require login
            )

            // Form-login for browser clients (Spring renders the login page)
            .formLogin(Customizer.withDefaults())

            // HTTP Basic for quick API testing (curl / Postman)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
