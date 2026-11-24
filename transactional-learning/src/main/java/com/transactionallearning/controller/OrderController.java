package com.transactionallearning.controller;

import com.transactionallearning.entity.Order;
import com.transactionallearning.entity.Product;
import com.transactionallearning.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService ){
        this.orderService=orderService;
    }

    @PostMapping("/placeOrder")
    public Order saveOrder(@RequestBody  Order order){
        return orderService.placeOrder(order);
    }

@PostMapping("product")
public Product postProduct(@RequestBody Product product){
        return orderService.createProduct(product);
}


}
