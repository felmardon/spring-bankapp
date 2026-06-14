package com.bankapp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Enables scheduling and async execution.
 *
 * <p>From ch10's {@code TaskConfig} (renamed for clarity).
 * {@code @EnableScheduling} activates {@code @Scheduled} methods
 * like {@link com.bankapp.job.FixedDepositProcessorJob}.
 * {@code @EnableAsync} activates {@code @Async} methods (ch15
 * async controller support, ch09 async repository queries).
 */
@Configuration
@EnableScheduling
@EnableAsync
public class SchedulingConfig {
}
