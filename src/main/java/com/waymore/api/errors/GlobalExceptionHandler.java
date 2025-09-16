package com.waymore.api.errors;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<Map<String,String>> handleTaskNotFoundException(TaskNotFoundException ex) {
		Map<String,String> errorResponse = new HashMap<>();
		errorResponse.put("error", "Not Found");
		errorResponse.put("message", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException ex) {
		Map<String,String> errorResponse = new HashMap<>();
		errorResponse.put("error", "Validation Error");
		errorResponse.put("message", ex.getBindingResult().getAllErrors().get(0).getDefaultMessage());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String,String>> handleGenericException(Exception ex) {
		Map<String,String> errorResponse = new HashMap<>();
		errorResponse.put("error", "Internal Server Error");
		errorResponse.put("message", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
	}
}
