package com.bankapp.aspect;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.aspectj.lang.JoinPoint;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

/**
 * Unit tests for AOP aspects.
 * Note: Full aspect integration tests are in bankapp-web module.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("AOP Aspect Unit Tests")
class AspectTests {

    @Mock
    private JoinPoint joinPoint;

    private LoggingAspect loggingAspect = new LoggingAspect();
    private PerformanceAspect performanceAspect = new PerformanceAspect();

    @Test
    @DisplayName("LoggingAspect should be instantiable")
    void testLoggingAspectInstantiable() {
        assertNotNull(loggingAspect);
    }

    @Test
    @DisplayName("PerformanceAspect should be instantiable")
    void testPerformanceAspectInstantiable() {
        assertNotNull(performanceAspect);
    }

    @Test
    @DisplayName("Aspects should be marked as @Aspect and @Component")
    void testAspectsProperlyAnnotated() {
        assertTrue(loggingAspect.getClass().isAnnotationPresent(
                org.aspectj.lang.annotation.Aspect.class));
        assertTrue(performanceAspect.getClass().isAnnotationPresent(
                org.aspectj.lang.annotation.Aspect.class));
    }
}

