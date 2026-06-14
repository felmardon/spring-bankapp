package com.bankapp.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

/**
 * Measures and logs execution time of every service method.
 *
 * <p>From ch11-aop-advices' {@code SampleAspect} {@code @Around} advice,
 * extracted into its own single-responsibility aspect.
 */
@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* com.bankapp.service.*Service.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        StopWatch watch = new StopWatch();
        watch.start();
        try {
            return pjp.proceed();
        } finally {
            watch.stop();
            log.debug("⏱ {}.{} completed in {} ms",
                    pjp.getTarget().getClass().getSimpleName(),
                    pjp.getSignature().getName(),
                    watch.getTotalTimeMillis());
        }
    }
}
