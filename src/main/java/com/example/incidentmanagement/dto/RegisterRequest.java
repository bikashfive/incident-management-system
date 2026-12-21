package com.example.incidentmanagement.dto;

import jakarta.validation.constraints.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record RegisterRequest(@NotBlank @Size(max = 100) String name, @NotBlank @Email String email,
		@NotBlank @Pattern(regexp = "^[0-9+() -]{7,20}$") String phoneNumber,
		@NotBlank @Size(min = 8, max = 100) String password, String address, String pinCode, String city,
		String country) {
}
