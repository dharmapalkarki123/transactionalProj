package com.transactionallearning.handler;

import com.transactionallearning.entity.Order;
import com.transactionallearning.repositories.OrderRepo;
import org.springframework.stereotype.Service;


@Service
public class OrderHandler {


     private final OrderRepo orderRepo;

     public OrderHandler(OrderRepo orderRepo){
         this.orderRepo=orderRepo;
     }

     public Order saveOrder(Order order){
         return orderRepo.save(order);
     }
}
