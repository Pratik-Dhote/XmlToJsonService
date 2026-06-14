package com.example.xmljsonservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponseGeneric<T> {

    private boolean success;

    private String message;

    private LocalDateTime timestamp;

    private T data;
}