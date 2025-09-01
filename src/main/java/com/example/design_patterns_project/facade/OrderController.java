package com.example.design_patterns_project.facade;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderFacade orderFacade;

    public OrderController(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
    }

    @GetMapping("/order")
    public String createOrder(@RequestParam String type,
                              @RequestParam double amount) {
        return orderFacade.placeOrder(type, amount);
    }
}
