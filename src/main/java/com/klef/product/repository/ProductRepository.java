package com.klef.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.klef.product.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Derived Query
    List<Product> findByCategory(String category);

    // Derived Query
    List<Product> findByPriceBetween(double min, double max);

    // JPQL Query - Sorting by price
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();

    // JPQL Query - Expensive products
    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List<Product> findExpensive(double price);

    // JPQL Query - Fetch by category
    @Query("SELECT p FROM Product p WHERE p.category = ?1")
    List<Product> fetchByCategory(String category);
}