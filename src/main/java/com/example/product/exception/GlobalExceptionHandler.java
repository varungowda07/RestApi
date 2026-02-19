package com.example.product.exception;

import com.example.product.dto.GlobalExceptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CategoryAlreadyExist.class)
    public ResponseEntity<GlobalExceptionDto> categoryAlreadyExist(CategoryAlreadyExist e, WebRequest webRequest) {
        GlobalExceptionDto globalExceptionDto = new GlobalExceptionDto(
                webRequest.getDescription(false),
                HttpStatus.CONFLICT,
                e.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(globalExceptionDto);
    }
    @ExceptionHandler(CategoryNameValidationException.class)
    public ResponseEntity<GlobalExceptionDto> categoryNameValidation(CategoryNameValidationException e,WebRequest webRequest) {
        GlobalExceptionDto globalExceptionDto = new GlobalExceptionDto(
                webRequest.getDescription(false),
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                LocalDateTime.now()
        );
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(globalExceptionDto);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlobalExceptionDto> globalException(Exception e,WebRequest webRequest) {
        GlobalExceptionDto globalExceptionDto = new GlobalExceptionDto(
                webRequest.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR,
                e.getMessage(),
                LocalDateTime.now()
        );
        return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(globalExceptionDto);
    }

}
