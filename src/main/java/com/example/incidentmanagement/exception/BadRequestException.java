package com.example.incidentmanagement.exception;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public class BadRequestException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public BadRequestException(String message) {
		super(message);
	}
}
