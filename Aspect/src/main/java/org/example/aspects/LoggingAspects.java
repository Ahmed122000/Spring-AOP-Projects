package org.example.aspects;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Order(1)
public class LoggingAspects {

    @Before("execution(* org.example.service..*.*(..))")
    public void logBefore(JoinPoint jp){
        System.out.println("Starting Executing: " + jp.getSignature().getName()+
                " with: " + Arrays.toString(jp.getArgs()));
    }


    @After("execution(* org.example.service..*.*(..))")
    public void logAfter(JoinPoint jp){
        System.out.println("The process is finished!!");
    }

    @AfterReturning(
            pointcut = ("execution(* org.example.service..*.*(..))"),
            returning = "result"
    )
    public void logAfterReturning(JoinPoint jp, Object result){
        System.out.println("The result: " + result);
    }

    @AfterThrowing(
            pointcut = ("execution(* org.example.service..*.*(..))"),
            throwing = "ex"
    )
    public void logAfterThrowing(JoinPoint jp, Exception ex){
        System.out.println("Error: " + ex.getMessage());
    }


}
