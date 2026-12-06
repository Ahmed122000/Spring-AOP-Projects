package org.example;

import org.example.config.AppConfig;
import org.example.service.AccountService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {

    public static void main(String[] args) {

        // 1. Initialize Spring Context
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // 2. Retrieve the AccountService bean
        // SavingAccountService is @Primary
        AccountService accountService =
                context.getBean(AccountService.class);

        accountService.getBalance();
        accountService.getBalance();// First call
        accountService.deposit(500);
        accountService.getBalance(); // Second call
        accountService.getBalance();
        // 7. Close context
        context.close();
    }
}