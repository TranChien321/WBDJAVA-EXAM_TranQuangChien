package com.codegym.kiem_tra_model_4.service;

import com.codegym.kiem_tra_model_4.model.Product;
import com.codegym.kiem_tra_model_4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public Page<Product> search(String name, Long price, Long categoryId, Pageable pageable) {
        if ((name == null || name.isEmpty()) && price == null && categoryId == null) {
            return repo.findAll(pageable);
        }
        return repo.search(name, price, categoryId, pageable);
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public Product findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public void deleteAllById(Iterable<Long> ids) {
        repo.deleteAllById(ids);
    }

    public Page<Product> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }
}