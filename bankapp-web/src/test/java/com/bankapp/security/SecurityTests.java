package com.bankapp.security;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

/**
 * Unit tests for security configuration classes.
 */
@DisplayName("Security Tests")
class SecurityTests {

    @Test
    @DisplayName("SecurityConfig should be instantiable")
    void testSecurityConfigInstantiable() {
        SecurityConfig config = new SecurityConfig();
        assertNotNull(config);
    }

    @Test
    @DisplayName("SecurityConfig should be annotated with @Configuration")
    void testSecurityConfigHasConfigurationAnnotation() {
        assertTrue(SecurityConfig.class.isAnnotationPresent(Configuration.class));
    }

    @Test
    @DisplayName("SecurityConfig should be annotated with @EnableWebSecurity")
    void testSecurityConfigHasEnableWebSecurityAnnotation() {
        assertTrue(SecurityConfig.class.isAnnotationPresent(EnableWebSecurity.class));
    }

    @Test
    @DisplayName("SecurityConfig should be annotated with @EnableMethodSecurity")
    void testSecurityConfigHasEnableMethodSecurityAnnotation() {
        assertTrue(SecurityConfig.class.isAnnotationPresent(EnableMethodSecurity.class));
    }

    @Test
    @DisplayName("SecurityConfig should have filterChain bean method")
    void testSecurityConfigHasFilterChainBeanMethod() throws NoSuchMethodException {
        assertNotNull(SecurityConfig.class.getMethod("filterChain", org.springframework.security.config.annotation.web.builders.HttpSecurity.class));
        assertTrue(SecurityConfig.class.getMethod("filterChain", org.springframework.security.config.annotation.web.builders.HttpSecurity.class)
                .isAnnotationPresent(Bean.class));
    }

    @Test
    @DisplayName("SecurityConfig should have passwordEncoder bean method")
    void testSecurityConfigHasPasswordEncoderBeanMethod() throws NoSuchMethodException {
        assertNotNull(SecurityConfig.class.getMethod("passwordEncoder"));
        assertTrue(SecurityConfig.class.getMethod("passwordEncoder")
                .isAnnotationPresent(Bean.class));
    }

    @Test
    @DisplayName("SecurityConfig should have inMemoryUsers bean method")
    void testSecurityConfigHasInMemoryUsersBeanMethod() throws NoSuchMethodException {
        assertNotNull(SecurityConfig.class.getMethod("inMemoryUsers", org.springframework.security.crypto.password.PasswordEncoder.class));
        assertTrue(SecurityConfig.class.getMethod("inMemoryUsers", org.springframework.security.crypto.password.PasswordEncoder.class)
                .isAnnotationPresent(Bean.class));
    }

    @Test
    @DisplayName("SecurityConfig inMemoryUsers should have @Profile annotation")
    void testSecurityConfigInMemoryUsersHasProfileAnnotation() throws NoSuchMethodException {
        assertTrue(SecurityConfig.class.getMethod("inMemoryUsers", org.springframework.security.crypto.password.PasswordEncoder.class)
                .isAnnotationPresent(Profile.class));
    }
}
