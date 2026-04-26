package com.web.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.web.service.*.*(..))")
    public void serviceMethods() {}

    @Before("serviceMethods()")
    public void logBefore(JoinPoint jt) {
        System.out.println("Calling: " + jt.getSignature().getName());
    }

    @Around("execution(* com.web.service.*.*(..))")
    public Object measureTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = jp.proceed();

        long duration = System.currentTimeMillis() - start;
        System.out.printf("Took %d ms%n".formatted(duration));
        return result;
    }

    @AfterReturning(
            pointcut = "serviceMethods()",
            returning = "result"
    )
    public void logAfter(JoinPoint jt, Object result) {
        System.out.println("Returned: " + result);
    }

    @AfterThrowing(
            pointcut = "serviceMethods()",
            throwing = "ex"
    )
    public void logException(JoinPoint jt, Exception ex) {
        System.out.printf("Exception in: %s -> %s "
                .formatted(jt.getSignature().getName(),
                        ex.getMessage()));
    }

    @After("serviceMethods()")
    public void logFinally(JoinPoint jp) {
        System.out.printf("Finished: %s%n".formatted(jp.getSignature().getName()));
    }
}
