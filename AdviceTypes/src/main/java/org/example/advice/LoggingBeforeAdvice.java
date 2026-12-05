package org.example.advice;

import org.springframework.lang.Nullable;

import java.lang.reflect.Method;
import java.util.Arrays;

public class LoggingBeforeAdvice implements org.springframework.aop.MethodBeforeAdvice {
    @Override
    public void before(Method method, Object[] args, @Nullable Object target) throws Throwable {
        System.out.println("Before: " + method.getName() + ", args = " + Arrays.toString(args));
    }
}
