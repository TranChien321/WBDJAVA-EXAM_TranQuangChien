package com.codegym.kiem_tra_model_4.repository;

import com.codegym.kiem_tra_model_4.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT p FROM Product p " +
            "WHERE (:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
            "AND (:price IS NULL OR p.price >= :price) " +
            "AND (:categoryId IS NULL OR p.category.id = :categoryId)")
    Page<Product> search(String name, Long price, Long categoryId, Pageable pageable);
}

