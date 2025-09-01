package com.example.design_patterns_project.facade;

import com.example.design_patterns_project.singleton.DatabaseConnection;
import com.example.design_patterns_project.strategy.CreditCardPayment;
import com.example.design_patterns_project.strategy.PaymentService;
import com.example.design_patterns_project.strategy.PixPayment;
import org.springframework.stereotype.Component;

@Component
public class OrderFacade {

    private final PaymentService paymentService;

    public OrderFacade(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public String placeOrder(String type, double amount) {
        // Garante uma única “conexão” (exemplo de Singleton em uso)
        DatabaseConnection.getInstance();

        if ("credit".equalsIgnoreCase(type)) {
            paymentService.setStrategy(new CreditCardPayment());
        } else if ("pix".equalsIgnoreCase(type)) {
            paymentService.setStrategy(new PixPayment());
        } else {
            return "Método de pagamento não suportado!";
        }

        return paymentService.processPayment(amount);
    }
}
