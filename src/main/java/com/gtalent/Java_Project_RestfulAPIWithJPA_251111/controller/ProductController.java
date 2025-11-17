package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.controller;

import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ApiResponse;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ProductPayload;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/product/{id}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable("id") String id) {
        return productService.getProductById(id);
    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/product")
    public ResponseEntity<ApiResponse> insertProduct(@RequestBody ProductPayload dto) {
        return productService.insertProduct(dto);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<ApiResponse> deleteProductById(@PathVariable("id") String id) {
        return productService.deleteProductById(id);
    }
}
