package com.ajay.ExceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = IdNotFound.class)
	public ResponseEntity<String> method1(IdNotFound id) {
		return new ResponseEntity<String>(id.getMessage(), HttpStatus.NOT_FOUND);
	}
}
