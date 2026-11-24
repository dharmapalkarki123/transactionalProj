package com.transactionallearning.repositories;

import com.transactionallearning.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepo extends JpaRepository<Product, Integer> {
}
