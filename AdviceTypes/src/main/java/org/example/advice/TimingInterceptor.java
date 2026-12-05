package org.example.advice;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class TimingInterceptor implements MethodInterceptor {
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        long start=  System.currentTimeMillis();
        System.out.println("Start: " + invocation.getMethod().getName());

        try{
            return invocation.proceed();
        }finally{
            System.out.println("End: "+invocation.getMethod().getName() + " took -> " + (System.currentTimeMillis() - start));
        }
    }
}
