package com.example.hars.aop;



import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // Before advice
    @Before("execution(* com.example.hars.controller.BlogController.*(..))")
    public void logBefore() {
        System.out.println("➡ A method in BlogController is about to execute...");
    }

    // After advice
    @After("execution(* com.example.hars.controller.BlogController.*(..))")
    public void logAfter() {
        System.out.println("✅ A method in BlogController has finished execution.");
    }

    // Around advice (before and after, with execution time)
    @Around("execution(* com.example.hars.controller.BlogController.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("⏱ Starting method: " + joinPoint.getSignature());
        Object result = joinPoint.proceed(); // execute the method
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("⏱ Method finished: " + joinPoint.getSignature() + " | Time taken: " + elapsed + " ms");
        return result;
    }
}
