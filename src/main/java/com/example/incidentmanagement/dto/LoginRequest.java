package com.example.incidentmanagement.dto;

import jakarta.validation.constraints.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {
}
