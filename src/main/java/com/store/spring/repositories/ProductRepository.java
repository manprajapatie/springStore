package com.store.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.spring.entities.Product;

//Because we take Long type of id in Product class, so we have to maintain that type here also
public interface ProductRepository extends JpaRepository<Product, Long>{

}
