package com.gtalent.Java_Project_RestfulAPIWithJPA_251111.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private boolean success;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private ErrorDetails error;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ErrorDetails {
        private int httpStatus;
        private String code;
        private String message;
    }

    public ApiResponse<T> success(T data) {
        return new ApiResponse<T>(true, data, null);
    }

    public ApiResponse<Void> error(ErrorDetails error) {
        return new ApiResponse<Void>(false, null, error);
    }
}
