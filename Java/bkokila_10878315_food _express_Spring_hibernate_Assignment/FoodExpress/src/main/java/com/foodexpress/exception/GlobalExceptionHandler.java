package com.foodexpress.exception;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.dao.*;
import java.util.*;
import java.time.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	ResponseEntity<?> missing(ResourceNotFoundException e) {
		return error(HttpStatus.NOT_FOUND, e.getMessage());
	}

	@ExceptionHandler({ IllegalArgumentException.class, IllegalStateException.class,
			DataIntegrityViolationException.class })
	ResponseEntity<?> bad(Exception e) {
		return error(HttpStatus.BAD_REQUEST, e.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	ResponseEntity<?> validation(MethodArgumentNotValidException e) {
		return error(HttpStatus.BAD_REQUEST, e.getBindingResult().getFieldErrors().stream()
				.map(x -> x.getField() + ": " + x.getDefaultMessage()).toList().toString());
	}

	private ResponseEntity<?> error(HttpStatus status, String message) {
		return ResponseEntity.status(status).body(Map.of("status", status.value(), "error", status.getReasonPhrase(),
				"message", message == null ? "Invalid request" : message, "timestamp", Instant.now().toString()));
	}
}
