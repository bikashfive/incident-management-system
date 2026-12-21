package com.example.incidentmanagement.exception;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@RestControllerAdvice
public class ApiExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	ResponseEntity<?> notFound(ResourceNotFoundException e) {
		return response(HttpStatus.NOT_FOUND, e.getMessage());
	}

	@ExceptionHandler(BadRequestException.class)
	ResponseEntity<?> badRequest(BadRequestException e) {
		return response(HttpStatus.BAD_REQUEST, e.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	ResponseEntity<?> validation(MethodArgumentNotValidException e) {
		Map<String, String> errors = new LinkedHashMap<>();
		e.getBindingResult().getFieldErrors().forEach(x -> errors.put(x.getField(), x.getDefaultMessage()));
		return ResponseEntity.badRequest()
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 400, "errors", errors));
	}

	private ResponseEntity<?> response(HttpStatus s, String m) {
		return ResponseEntity.status(s)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", s.value(), "message", m));
	}
}
