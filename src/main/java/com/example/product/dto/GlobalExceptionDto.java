package com.example.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
public class GlobalExceptionDto {
    private String urlPath;
    private HttpStatusCode httpStatusCode;
    private String errorMessage;
    private LocalDateTime localDateTime;


}
