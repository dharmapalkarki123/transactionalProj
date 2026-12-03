package com.transactionallearning.service;

import com.transactionallearning.entity.Order;
import com.transactionallearning.entity.Product;
import com.transactionallearning.handler.AuditHandler;
import com.transactionallearning.handler.InventoryHandler;
import com.transactionallearning.handler.OrderHandler;
import com.transactionallearning.repositories.OrderRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final OrderHandler orderHandler;
    private final InventoryHandler inventoryHandler;
    private final AuditHandler auditHandler;

    public OrderService(OrderHandler orderHandler, InventoryHandler inventoryHandler
    ,AuditHandler auditHandler) {
        this.orderHandler = orderHandler;
        this.inventoryHandler = inventoryHandler;
        this.auditHandler = auditHandler;
    }


    // REQUIRED : join an existing transaction or create a new one if not exist
    // REQUIRES_NEW : Always create a new transaction , suspending if any existing transaction
    // MANDATORY : Require an existing transaction , if nothing found it will throw exception
    // NEVER : Ensure the method will run without transaction , throw an exception if found any
    // NOT_SUPPORTED : Execute method without transaction, suspending any active transaction
    // SUPPORTS : Supports if there is any active transaction , if not execute without transaction
    // NESTED : Execute within a nested transaction, allowing nested transaction
    // to rollback independently if there is any exception without impacting outer transaction

    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.READ_COMMITTED)
    public Order placeOrder(Order order){
        //get product inventory
        Product product=inventoryHandler.getProduct(order.getProductId());

        //validate stockavilabilty
        ValidateStock(order, product);

        //update total price in orderEntity
        order.setTotalPrice((int) (order.getQuantity()*product.getPrice()));

        Order SaveOrder=null;
        try{
            //save order
           orderHandler.saveOrder(order);

            //update inventory by subtracting order quantity from inventory
            updateInventoryStock(order, product);

            auditHandler.logAuditDetails(order,"Order Placement Sucess");



        } catch (Exception ex){

            auditHandler.logAuditDetails(order,"OrderPlacement Failed");

            throw ex;
        }





        return SaveOrder;

    }

    private static void ValidateStock(Order order, Product product) {
        if(product.getStockQuantity()< order.getQuantity()){
            throw new RuntimeException("Product has no stock");
        }
    }

    private void updateInventoryStock(Order order, Product product) {
        int avilabaleQuantity = product.getStockQuantity() - order.getQuantity();
        product.setStockQuantity(avilabaleQuantity);
        inventoryHandler.updateProduct(product);
    }

    public Product createProduct(Product product) {
        return inventoryHandler.updateProduct(product);
    }


}
