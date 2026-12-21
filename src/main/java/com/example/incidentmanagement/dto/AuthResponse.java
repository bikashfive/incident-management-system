package com.example.incidentmanagement.dto;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record AuthResponse(String token, String tokenType, Long userId, String name, String email) {
}
