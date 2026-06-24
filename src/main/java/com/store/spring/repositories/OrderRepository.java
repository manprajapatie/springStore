package com.store.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.spring.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
