package com.transactionallearning.handler;

import com.transactionallearning.entity.Product;
import com.transactionallearning.repositories.InventoryRepo;
import org.springframework.stereotype.Service;

@Service
public class InventoryHandler {

    private final InventoryRepo inventoryRepo;

    public InventoryHandler(InventoryRepo inventoryRepo) {
         this.inventoryRepo=inventoryRepo;
     }

     public Product updateProduct(Product product) {

        if(product.getPrice()>6000){
            throw new RuntimeException("DB crashed ");
        }

        return inventoryRepo.save(product);
     }

     public Product getProduct(int id){
        return inventoryRepo.findById(id).orElseThrow(
                ()->new RuntimeException("Product not found with " +id));
     }




}
