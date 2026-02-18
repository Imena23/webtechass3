package com.example.webtechass2.repository.ecommerce;

import com.example.webtechass2.model.ecommerce.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findByBrandIgnoreCase(String brand);

    List<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);

    List<Product> findByPriceBetween(Double min, Double max);

    List<Product> findByStockQuantityGreaterThan(int quantity);
}
