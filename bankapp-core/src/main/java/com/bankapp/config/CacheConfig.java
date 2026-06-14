package com.bankapp.config;

import java.util.List;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Enables Spring's caching abstraction with in-memory caches.
 *
 * <p>From ch10's {@code CacheConfig}. Uses {@link SimpleCacheManager}
 * backed by {@link ConcurrentMapCache} — no external cache server needed.
 * Swap to Redis, Caffeine, or EhCache by replacing this bean.
 *
 * <p>Cache names used by the service layer:
 * <ul>
 *   <li>{@code fixedDepositList} — caches the full listing
 *       (evicted on any create/edit/close)</li>
 *   <li>{@code fixedDeposit} — caches individual deposits by ID</li>
 * </ul>
 */
@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        SimpleCacheManager cacheManager = new SimpleCacheManager();
        cacheManager.setCaches(List.of(
                new ConcurrentMapCache("fixedDepositList"),
                new ConcurrentMapCache("fixedDeposit")
        ));
        return cacheManager;
    }
}
