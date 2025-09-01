package com.example.design_patterns_project.strategy;

public class PixPayment implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "Pagamento de R$" + amount + " realizado via PIX";
    }
}
