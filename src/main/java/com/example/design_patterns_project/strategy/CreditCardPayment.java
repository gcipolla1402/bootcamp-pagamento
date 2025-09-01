package com.example.design_patterns_project.strategy;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "Pagamento de R$" + amount + " realizado com Cartão de Crédito";
    }
}
