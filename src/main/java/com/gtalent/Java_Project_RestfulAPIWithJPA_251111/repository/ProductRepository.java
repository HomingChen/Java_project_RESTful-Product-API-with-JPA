package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.repository;

import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
