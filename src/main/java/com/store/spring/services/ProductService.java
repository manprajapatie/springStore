package com.store.spring.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.store.spring.entities.Product;
import com.store.spring.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

//With Service it will be available to my controller
@Service
@RequiredArgsConstructor

public class ProductService {
    private final ProductRepository productRepository;

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStockQuantity(product.getStockQuantity());

        return productRepository.save(existingProduct);
    }

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id" + id));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
