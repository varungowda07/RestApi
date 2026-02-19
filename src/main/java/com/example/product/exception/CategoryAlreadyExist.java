package com.example.product.exception;

public class CategoryAlreadyExist extends RuntimeException{
    public CategoryAlreadyExist(String message) {
        super(message);
    }
}
