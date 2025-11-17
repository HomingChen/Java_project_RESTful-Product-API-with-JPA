package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private LocalDateTime createAt;

    @Column(length = 500, nullable = false)
    private String name;

    @Column(length = 100, nullable = false)
    private String brand;

    public Product(ProductPayload dto){
        this.createAt = LocalDateTime.now();
        this.name = dto.getName();
        this.brand = dto.getBrand();
    }
}
