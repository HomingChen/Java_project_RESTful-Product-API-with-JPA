package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.handler;

import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ApiResponse;
import com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model.ProductNotFoundException;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ApiResponse> handleProductNotFound(ProductNotFoundException e) {
        ApiResponse.ErrorDetails error = new ApiResponse.ErrorDetails(HttpStatus.NOT_FOUND.value(), "not_found", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse().error(error));
    }

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<ApiResponse> handleIdFormat(NumberFormatException e) {
        ApiResponse.ErrorDetails error = new ApiResponse.ErrorDetails(HttpStatus.BAD_REQUEST.value(), "bad_request", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse().error(error));
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse> handleNoHandlerFound(NoHandlerFoundException e) {
        ApiResponse.ErrorDetails error = new ApiResponse.ErrorDetails(HttpStatus.BAD_REQUEST.value(), "bad_request", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse().error(error));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleInternalServerError() {
        ApiResponse.ErrorDetails error = new ApiResponse.ErrorDetails(HttpStatus.INTERNAL_SERVER_ERROR.value(), "internal_server_error", "internal server error");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse().error(error));
    }
}
