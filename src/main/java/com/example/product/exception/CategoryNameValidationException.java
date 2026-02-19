package com.example.product.exception;

public class CategoryNameValidationException extends RuntimeException{
    public CategoryNameValidationException(String message) {
        super(message);
    }
}
