package com.store.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.spring.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
