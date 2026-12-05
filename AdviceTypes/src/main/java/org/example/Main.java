package org.example;

import org.example.advice.LoggingAfterReturningAdvice;
import org.example.advice.LoggingBeforeAdvice;
import org.example.advice.LoggingThrowAdvice;
import org.example.advice.TimingInterceptor;
import org.example.service.InventoryService;
import org.example.service.InventoryServiceImpl;
import org.springframework.aop.Advisor;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;




//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void ImplementProxyFactory(){
        InventoryService target = new InventoryServiceImpl();
        ProxyFactory factory = new ProxyFactory(target);
        factory.addAdvice(new LoggingBeforeAdvice());
        factory.addAdvice(new LoggingAfterReturningAdvice());
        factory.addAdvice(new LoggingThrowAdvice());
        factory.addAdvice(new TimingInterceptor());

        InventoryService proxy = (InventoryService) factory.getProxy();
        proxy.checkStock("product");
    }

    public static void ImplementSelectiveProxyFactory(){
        InventoryService target = new InventoryServiceImpl();
        NameMatchMethodPointcut pointCut = new NameMatchMethodPointcut();
        pointCut.setMappedName("reserveStock");
        Advisor advisor = new DefaultPointcutAdvisor(pointCut, new LoggingBeforeAdvice());
        ProxyFactory factory = new ProxyFactory(target);
        factory.addAdvisor(advisor);
        factory.getProxy();

        InventoryService proxy = (InventoryService) factory.getProxy();
        proxy.reserveStock("product", 120);
    }

    public static void ImplementBeanProxyFactory(){
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        InventoryService inventoryService = context.getBean("inventoryService", InventoryService.class);
        inventoryService.reserveStock("product", 120);
        context.close();

    }
    static void main() {

        System.out.println("Proxy Factory");
        System.out.println("===========================");
        ImplementProxyFactory();
        System.out.println("----------------------------");

        System.out.println("Selective Proxy Factory");
        System.out.println("===========================");
        ImplementSelectiveProxyFactory();
        System.out.println("----------------------------");

        System.out.println("wired Proxy Factory (Beans)");
        System.out.println("===========================");
        ImplementBeanProxyFactory();

    }
}
