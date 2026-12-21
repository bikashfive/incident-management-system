package com.example.incidentmanagement.dto;

import com.example.incidentmanagement.entity.*;
import java.time.LocalDateTime;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public record IncidentResponse(Long id, String incidentId, IncidentType incidentType, String personName,
		String personEmail, String personPhone, String reporterName, String details, LocalDateTime reportedAt,
		Priority priority, IncidentStatus status) {
}
