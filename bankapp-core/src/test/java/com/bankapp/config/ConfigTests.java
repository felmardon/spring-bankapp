package com.bankapp.config;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Unit tests for configuration classes.
 */
@DisplayName("Configuration Tests")
class ConfigTests {

    @Test
    @DisplayName("CacheConfig should be instantiable")
    void testCacheConfigInstantiable() {
        CacheConfig cacheConfig = new CacheConfig();
        assertNotNull(cacheConfig);
    }

    @Test
    @DisplayName("CacheConfig should be annotated with @Configuration")
    void testCacheConfigHasConfigurationAnnotation() {
        assertTrue(CacheConfig.class.isAnnotationPresent(Configuration.class));
    }

    @Test
    @DisplayName("CacheConfig should be annotated with @EnableCaching")
    void testCacheConfigHasEnableCachingAnnotation() {
        assertTrue(CacheConfig.class.isAnnotationPresent(EnableCaching.class));
    }

    @Test
    @DisplayName("CacheConfig should create CacheManager bean")
    void testCacheConfigCreatesCacheManager() {
        CacheConfig cacheConfig = new CacheConfig();
        CacheManager cacheManager = cacheConfig.cacheManager();
        
        assertNotNull(cacheManager);
        assertTrue(cacheManager.getCacheNames().contains("fixedDepositList"));
        assertTrue(cacheManager.getCacheNames().contains("fixedDeposit"));
    }

    @Test
    @DisplayName("SchedulingConfig should be instantiable")
    void testSchedulingConfigInstantiable() {
        SchedulingConfig schedulingConfig = new SchedulingConfig();
        assertNotNull(schedulingConfig);
    }

    @Test
    @DisplayName("SchedulingConfig should be annotated with @Configuration")
    void testSchedulingConfigHasConfigurationAnnotation() {
        assertTrue(SchedulingConfig.class.isAnnotationPresent(Configuration.class));
    }

    @Test
    @DisplayName("SchedulingConfig should be annotated with @EnableScheduling")
    void testSchedulingConfigHasEnableSchedulingAnnotation() {
        assertTrue(SchedulingConfig.class.isAnnotationPresent(EnableScheduling.class));
    }

    @Test
    @DisplayName("SchedulingConfig should be annotated with @EnableAsync")
    void testSchedulingConfigHasEnableAsyncAnnotation() {
        assertTrue(SchedulingConfig.class.isAnnotationPresent(EnableAsync.class));
    }

    @Test
    @DisplayName("DataInitializer should be instantiable")
    void testDataInitializerInstantiable() {
        DataInitializer dataInitializer = new DataInitializer();
        assertNotNull(dataInitializer);
    }

    @Test
    @DisplayName("DataInitializer should be annotated with @Configuration")
    void testDataInitializerHasConfigurationAnnotation() {
        assertTrue(DataInitializer.class.isAnnotationPresent(Configuration.class));
    }
}
