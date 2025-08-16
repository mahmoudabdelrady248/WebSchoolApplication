package com.eazybytes.eazyschool.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;

@Slf4j
@Aspect
@Component
public class LoggerAspect {

    @Around(value = "execution(* com.eazybytes.eazyschool.*.*.*(..))")//packages inside it classes inside it methods
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info(joinPoint.getSignature().toString() + " method execution start");
        Instant start = Instant.now();
        Object result = joinPoint.proceed();
        Instant finish = Instant.now();
        long timeElapsed = Duration.between(start, finish).toMillis();
        log.info("Time took to execute " + joinPoint.getSignature().toString() + " method is : " + timeElapsed + " ms");
        log.info(joinPoint.getSignature().toString() + " method execution end");
        return result;
    }

    @AfterThrowing(value = "execution(* com.eazybytes.eazyschool.*.*.*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) throws Throwable {
        log.error(joinPoint.getSignature().toString() + " an exception happened due to : " + ex.toString());
    }
}
