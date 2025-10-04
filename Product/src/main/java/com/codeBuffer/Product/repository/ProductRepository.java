package com.codeBuffer.Product.repository;

import com.codeBuffer.Product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
