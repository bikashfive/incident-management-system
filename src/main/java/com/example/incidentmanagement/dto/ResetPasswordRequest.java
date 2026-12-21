package com.example.incidentmanagement.dto;

import jakarta.validation.constraints.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record ResetPasswordRequest(@NotBlank String token, @NotBlank @Size(min = 8, max = 100) String newPassword) {
}
