package com.bankapp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security configuration.
 *
 * <p>Consolidated from:
 * <ul>
 *   <li>ch16 {@code WebRequestSecurityConfig} — in-memory auth,
 *       role-based access, form login, remember-me</li>
 *   <li>ch16 {@code MethodSecurityConfig} — {@code @Secured} /
 *       {@code @PreAuthorize} method-level security</li>
 *   <li>ch16-bankapp-db-security — JDBC-backed auth, BCrypt,
 *       ACL (ACL omitted for simplicity)</li>
 * </ul>
 *
 * <p>Key modernizations:
 * <ul>
 *   <li>{@code SecurityFilterChain} bean replaces the deprecated
 *       {@code WebSecurityConfigurerAdapter}</li>
 *   <li>HTTP Basic auth for the REST API (no JSP login page needed)</li>
 *   <li>{@code @EnableMethodSecurity} replaces
 *       {@code @EnableGlobalMethodSecurity}</li>
 *   <li>Stateless sessions for the API layer</li>
 * </ul>
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true)
public class SecurityConfig {

    // ── HTTP security filter chain ──

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // CSRF disabled for REST API; re-enable if adding form-based UI
            .csrf(csrf -> csrf.disable())

            // Stateless sessions — each request carries credentials
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // Authorization rules (from ch16's intercept-url patterns)
            .authorizeHttpRequests(auth -> auth
                // H2 console open for dev
                .requestMatchers("/h2-console/**").permitAll()
                // Read endpoints: any authenticated user
                .requestMatchers(HttpMethod.GET, "/api/**")
                    .hasAnyRole("CUSTOMER", "ADMIN")
                // Write endpoints: admin only for accounts, any role for deposits
                .requestMatchers(HttpMethod.POST, "/api/accounts/**")
                    .hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/fixed-deposits/**")
                    .hasAnyRole("CUSTOMER", "ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/**")
                    .hasAnyRole("CUSTOMER", "ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/**")
                    .hasRole("ADMIN")
                // Everything else requires authentication
                .anyRequest().authenticated()
            )

            // HTTP Basic for REST clients (from ch19 secured webservice)
            .httpBasic(Customizer.withDefaults())

            // Security headers (from ch16: cache-control + XSS protection)
            .headers(headers -> headers
                .cacheControl(Customizer.withDefaults())
                .xssProtection(Customizer.withDefaults())
                // Allow H2 console frames in dev
                .frameOptions(frame -> frame.sameOrigin())
            );

        return http.build();
    }

    // ── Password encoder (BCrypt, from ch16) ──

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ── In-memory users (dev / default profile) ──
    // Swap for JdbcUserDetailsManager or custom UserDetailsService
    // in production (ch16-db-security pattern).

    @Bean
    @Profile({"dev", "default"})
    public UserDetailsService inMemoryUsers(PasswordEncoder encoder) {
        return new InMemoryUserDetailsManager(
            User.builder()
                .username("admin")
                .password(encoder.encode("admin123"))
                .roles("ADMIN")
                .build(),
            User.builder()
                .username("customer1")
                .password(encoder.encode("cust123"))
                .roles("CUSTOMER")
                .build(),
            User.builder()
                .username("customer2")
                .password(encoder.encode("cust123"))
                .roles("CUSTOMER")
                .build()
        );
    }
}
