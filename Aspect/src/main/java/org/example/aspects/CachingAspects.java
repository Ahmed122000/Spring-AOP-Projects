package org.example.aspects;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Aspect
@Component
@Order(2)
public class CachingAspects {

    HashMap<String, Object> cache = new HashMap<>();

    @Around("@annotation(org.example.annotation.Cachable)")
    Object checkCach(ProceedingJoinPoint pjp) throws Throwable{
        String account = pjp.getClass().getName();
        System.out.println("checking cache...!");

        if(cache.containsKey(account)) {
            System.out.println("cache hit...");
            return cache.get(account);
        }

        try {
            Object result =  pjp.proceed();
            cache.put(account, result);
            return result;
        }finally {
            System.out.println("Operation is done");
        }

    }

    @Around("execution(* org.example.service..*.deposit(..)) || " +
            "execution(* org.example.service..*.withdraw(..))")
    Object invalidateCache(ProceedingJoinPoint pjp) throws Throwable{
        String account = pjp.getClass().getName();
        Object result = pjp.proceed();
        cache.remove(account);
        System.out.println("cache invalidated");
        return result;
    }
}
