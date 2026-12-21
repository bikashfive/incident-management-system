package com.example.incidentmanagement.dto;

import jakarta.validation.constraints.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record ForgotPasswordRequest(@NotBlank @Email String email) {
}
