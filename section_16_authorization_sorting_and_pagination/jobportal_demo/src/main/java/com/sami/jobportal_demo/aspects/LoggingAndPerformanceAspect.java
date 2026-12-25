package com.sami.jobportal_demo.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAndPerformanceAspect {

    // -- WHEN & WHICH(Pointcut)
    // @Around("@annotation(com.sami.jobportal_demo.aspects.LogAspect)")
    @Around("execution(* com.sami.jobportal_demo..*.*(..))")
    public Object logAndMeasureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // -- WHAT
        // ---- BEFORE
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().toShortString();
        Object[] methodArgs = joinPoint.getArgs();
        log.info("➡️ Entering method: {}", methodName);
        // As for security, sometimes we don't use it, because arguments may contain passwords or secure data
        log.info("📥 Arguments: {}", Arrays.toString(methodArgs));

        // Proceed with actual business method
        Object result = joinPoint.proceed();

        // ---- AFTER
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("✅ Method executed successfully: {}", methodName);
        log.info("⏱ Execution time: {} ms", executionTime);

        return result;
    }
}
