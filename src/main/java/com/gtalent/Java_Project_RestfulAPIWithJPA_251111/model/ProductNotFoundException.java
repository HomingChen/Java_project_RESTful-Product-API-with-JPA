package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String message) {
        super(message);
    }
}
