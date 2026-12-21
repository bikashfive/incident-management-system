package com.example.incidentmanagement.controller;

import com.example.incidentmanagement.dto.*;
import com.example.incidentmanagement.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {
	private final IncidentService service;

	@PostMapping
	public ResponseEntity<IncidentResponse> create(Authentication a, @Valid @RequestBody IncidentRequest r) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(a.getName(), r));
	}

	@GetMapping
	public List<IncidentResponse> getAll(Authentication a) {
		return service.getAll(a.getName());
	}

	@GetMapping("/{incidentId}")
	public IncidentResponse getOne(Authentication a, @PathVariable String incidentId) {
		return service.getOne(a.getName(), incidentId);
	}

	@PutMapping("/{incidentId}")
	public IncidentResponse update(Authentication a, @PathVariable String incidentId,
			@Valid @RequestBody IncidentRequest r) {
		return service.update(a.getName(), incidentId, r);
	}

	@GetMapping("/reporter-lookup")
	public Map<String, String> lookup(Authentication a, @RequestParam String email) {
		return service.lookupReporter(a.getName(), email);
	}
}
