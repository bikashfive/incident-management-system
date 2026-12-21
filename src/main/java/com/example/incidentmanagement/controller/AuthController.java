package com.example.incidentmanagement.controller;

import com.example.incidentmanagement.dto.*;
import com.example.incidentmanagement.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	private final AuthService service;

	@PostMapping("/register")
	public ResponseEntity<MessageResponse> register(@Valid @RequestBody RegisterRequest r) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.register(r));
	}

	@PostMapping("/login")
	public AuthResponse login(@Valid @RequestBody LoginRequest r) {
		return service.login(r);
	}

	@PostMapping("/forgot-password")
	public MessageResponse forgot(@Valid @RequestBody ForgotPasswordRequest r) {
		return service.forgotPassword(r);
	}

	@PostMapping("/reset-password")
	public MessageResponse reset(@Valid @RequestBody ResetPasswordRequest r) {
		return service.resetPassword(r);
	}
}
