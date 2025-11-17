package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.service;

import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.handler.ErrorHandler;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ApiResponse;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.Product;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ProductNotFoundException;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ProductPayload;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    ErrorHandler errorHandler;

    public ResponseEntity<ApiResponse> getProductById(String id) {
        try {
            Optional<Product> product = productRepository.findById(Integer.parseInt(id));
            if (product.isPresent()) {
                ApiResponse<Product> response = new ApiResponse<Product>().success(product.get());
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else {
                String message = "fail to find product with id=" + id;
                throw new ProductNotFoundException(message);
            }
        } catch (ProductNotFoundException e) {
            return errorHandler.handleProductNotFound(e);
        } catch (NumberFormatException e) {
            NumberFormatException error = new NumberFormatException("suspicious id format");
            return errorHandler.handleIdFormat(error);
        } catch (Exception e) {
            return errorHandler.handleInternalServerError();
        }
    }

    public ResponseEntity<ApiResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        try {
            if (products.isEmpty()){
                ApiResponse<String> response = new ApiResponse<String>().success("no content");
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
            } else {
                ApiResponse<List<Product>> response = new ApiResponse<List<Product>>().success(products);
                return ResponseEntity.status(HttpStatus.OK).body(response);
            }
        } catch (Exception e) {
            return errorHandler.handleInternalServerError();
        }
    }

    public ResponseEntity<ApiResponse> insertProduct(ProductPayload dto) {
        try {
            productRepository.save(new Product(dto));
            ApiResponse response = new ApiResponse().success(null);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            return errorHandler.handleInternalServerError();
        }
    }

    public ResponseEntity<ApiResponse> deleteProductById(String id) {
        try {
            productRepository.deleteById(Integer.parseInt(id));
            Optional<Product> product = productRepository.findById(Integer.parseInt(id));
            if (product.isEmpty()) {
                ApiResponse response = new ApiResponse().success(null);
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else {
                throw new Exception();
            }
        } catch (NumberFormatException e) {
            NumberFormatException error = new NumberFormatException("due to suspicious id format, no data had been deleted");
            return errorHandler.handleIdFormat(error);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return errorHandler.handleInternalServerError();
        }
    }

}
