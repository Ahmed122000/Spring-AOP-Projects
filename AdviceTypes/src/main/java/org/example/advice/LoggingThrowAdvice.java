package org.example.advice;

import org.springframework.aop.ThrowsAdvice;

import java.lang.reflect.Method;

public class LoggingThrowAdvice implements ThrowsAdvice {
    public void afterThrowing(Method method, Object[]args, Object target, Exception ex){
        System.out.println("Error in: " +method.getName() + ": " + ex.getMessage());
    }
}
