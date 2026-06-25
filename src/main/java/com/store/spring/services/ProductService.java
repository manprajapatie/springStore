package com.store.spring.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.store.spring.entities.Product;

//With Service it will be available to my controller
@Service
public class ProductService {

    public Product createProduct(Product product) {
        return null;
    }

    public Product updateProduct(Long id, Product product) {
        return null;
    }

    public List<Product> getProducts() {
        return null;
    }

    public Product getProductById(Long id) {
        return null;
    }

    public void deleteProduct(Long id) {
    }
}
