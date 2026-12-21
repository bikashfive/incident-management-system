package com.example.incidentmanagement.dto;

import com.example.incidentmanagement.entity.*;
import jakarta.validation.constraints.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record IncidentRequest(@NotNull IncidentType incidentType, @NotBlank @Size(max = 120) String personName,
		@Email String personEmail, String personPhone, @NotBlank @Size(max = 1000) String details,
		@NotNull Priority priority, @NotNull IncidentStatus status) {
}
