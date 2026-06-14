package com.bankapp.reactive.config;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;

/**
 * Unit tests for reactive configuration classes.
 */
@DisplayName("Reactive Configuration Tests")
class ConfigTests {

    @Test
    @DisplayName("ReactiveDataInitializer should be instantiable")
    void testReactiveDataInitializerInstantiable() {
        ReactiveDataInitializer initializer = new ReactiveDataInitializer();
        assertNotNull(initializer);
    }

    @Test
    @DisplayName("ReactiveDataInitializer should be annotated with @Configuration")
    void testReactiveDataInitializerHasConfigurationAnnotation() {
        assertTrue(ReactiveDataInitializer.class.isAnnotationPresent(Configuration.class));
    }

    @Test
    @DisplayName("ReactiveSecurityConfig should be instantiable")
    void testReactiveSecurityConfigInstantiable() {
        ReactiveSecurityConfig config = new ReactiveSecurityConfig();
        assertNotNull(config);
    }

    @Test
    @DisplayName("ReactiveSecurityConfig should be annotated with @Configuration")
    void testReactiveSecurityConfigHasConfigurationAnnotation() {
        assertTrue(ReactiveSecurityConfig.class.isAnnotationPresent(Configuration.class));
    }

    @Test
    @DisplayName("ReactiveSecurityConfig should be annotated with @EnableWebFluxSecurity")
    void testReactiveSecurityConfigHasEnableWebFluxSecurityAnnotation() {
        assertTrue(ReactiveSecurityConfig.class.isAnnotationPresent(EnableWebFluxSecurity.class));
    }

    @Test
    @DisplayName("ReactiveSecurityConfig should be annotated with @EnableReactiveMethodSecurity")
    void testReactiveSecurityConfigHasEnableReactiveMethodSecurityAnnotation() {
        assertTrue(ReactiveSecurityConfig.class.isAnnotationPresent(EnableReactiveMethodSecurity.class));
    }
}
