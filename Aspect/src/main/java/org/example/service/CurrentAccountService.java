package org.example.service;


import org.example.annotation.Cachable;
import org.springframework.stereotype.Service;

@Service
public class CurrentAccountService implements AccountService{

    double initialBalance = 10_000;

    @Override
    public double withdraw(double amount) {
        if(amount > initialBalance+2000) throw new IllegalStateException("Can't withdraw");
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
