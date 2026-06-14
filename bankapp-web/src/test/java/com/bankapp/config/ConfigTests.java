package com.bankapp.config;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Unit tests for web configuration classes.
 */
@DisplayName("Web Configuration Tests")
class ConfigTests {

    @Test
    @DisplayName("WebConfig should be instantiable")
    void testWebConfigInstantiable() {
        WebConfig config = new WebConfig(null);
        assertNotNull(config);
    }

    @Test
    @DisplayName("WebConfig should be annotated with @Configuration")
    void testWebConfigHasConfigurationAnnotation() {
        assertTrue(WebConfig.class.isAnnotationPresent(Configuration.class));
    }

    @Test
    @DisplayName("WebConfig should implement WebMvcConfigurer")
    void testWebConfigImplementsWebMvcConfigurer() {
        assertTrue(WebMvcConfigurer.class.isAssignableFrom(WebConfig.class));
    }
}
