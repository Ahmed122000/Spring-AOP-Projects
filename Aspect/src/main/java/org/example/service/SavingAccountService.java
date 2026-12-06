package org.example.service;

import org.example.annotation.Cachable;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class SavingAccountService implements AccountService{

    double initialBalance = 5000;
    @Override

    public double withdraw(double amount) {
        if(amount > initialBalance) throw new IllegalStateException("Can't withdraw");
        initialBalance -= amount;
        return initialBalance;
    }

    @Override
    public double deposit(double amount) {
        initialBalance += amount;
        return initialBalance;
    }

    @Cachable
    @Override
    public double getBalance() {
        return initialBalance;
    }
}
