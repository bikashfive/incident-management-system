package com.example.incidentmanagement.controller;

import com.example.incidentmanagement.location.PincodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {
	private final PincodeService service;

	@GetMapping("/pincode/{pinCode}")
	public Map<String, String> lookup(@PathVariable String pinCode) {
		return service.lookup(pinCode);
	}
}
