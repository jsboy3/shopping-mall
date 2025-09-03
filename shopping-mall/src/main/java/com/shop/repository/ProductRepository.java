package com.shop.repository;

import com.shop.entity.Product;
import com.shop.entity.Product.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    List<Product> findByCategory(ProductCategory category);
    
    List<Product> findByNameContainingIgnoreCase(String name);
    
    List<Product> findByPriceBetween(Integer minPrice, Integer maxPrice);
    
    List<Product> findByStockGreaterThan(Integer stock);
}
