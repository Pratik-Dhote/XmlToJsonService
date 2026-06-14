package com.example.xmljsonservice.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.xmljsonservice.dto.ApiResponseGeneric;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	// this method for handling the Validation exception
	@ExceptionHandler(InvalidXmlException.class)
	public ResponseEntity<ApiResponseGeneric<Object>>
	handleInvalidXmlException(
	        InvalidXmlException ex) {

	    log.error("XML Validation Error: ", ex);

	    ApiResponseGeneric<Object> response =
	            new ApiResponseGeneric<>();

	    response.setSuccess(false);
	    response.setMessage("XML Validation Failed");
	    response.setTimestamp(LocalDateTime.now());
	    response.setData(ex.getMessage());

	    return new ResponseEntity<>(
	            response,
	            HttpStatus.BAD_REQUEST);
	}
	
	// generic handler catches everything else
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiResponseGeneric<Object>> handleException(
	            Exception ex) {

	        log.error("Exception occurred: ", ex);

	        ApiResponseGeneric<Object> response =
	                new ApiResponseGeneric<>();

	        response.setSuccess(false);
	        response.setMessage("Invalid XML Request");
	        response.setTimestamp(LocalDateTime.now());
	        response.setData(ex.getMessage());

	        return new ResponseEntity<>(
	                response,
	                HttpStatus.BAD_REQUEST
	        );
	    }
}
