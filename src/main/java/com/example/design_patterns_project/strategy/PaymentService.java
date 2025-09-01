package com.example.design_patterns_project.strategy;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public String processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("Nenhuma forma de pagamento definida!");
        }
        return strategy.pay(amount);
    }
}
