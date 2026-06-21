package com.store.spring.entities;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Entity, Table is came from jpa
@Entity
@Table(name = "products")
//They are came from lombok
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder


public class Product {
    private Long id;
    private String name;
    private String description;
    private String category;
    private BigDecimal price;
    private Integer stockQuantity;

}
