package com.example.incidentmanagement.service;

import com.example.incidentmanagement.dto.*;
import com.example.incidentmanagement.entity.*;
import com.example.incidentmanagement.exception.BadRequestException;
import com.example.incidentmanagement.repository.*;
import com.example.incidentmanagement.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@Service
@RequiredArgsConstructor
public class AuthService {
	private final UserRepository users;
	private final PasswordResetTokenRepository tokens;
	private final PasswordEncoder encoder;
	private final AuthenticationManager authManager;
	private final JwtService jwt;
	@Value("${app.password-reset.expiration-minutes:30}")
	private long resetMinutes;

	public MessageResponse register(RegisterRequest r) {
		if (users.existsByEmail(r.email().toLowerCase()))
			throw new BadRequestException("Email is already registered");
		if (users.existsByPhoneNumber(r.phoneNumber()))
			throw new BadRequestException("Phone number is already registered");
		AppUser u = new AppUser();
		u.setName(r.name());
		u.setEmail(r.email().toLowerCase());
		u.setPhoneNumber(r.phoneNumber());
		u.setPassword(encoder.encode(r.password()));
		u.setAddress(r.address());
		u.setPinCode(r.pinCode());
		u.setCity(r.city());
		u.setCountry(r.country());
		users.save(u);
		return new MessageResponse("User registered successfully");
	}

	public AuthResponse login(LoginRequest r) {
		authManager.authenticate(new UsernamePasswordAuthenticationToken(r.email().toLowerCase(), r.password()));
		AppUser u = users.findByEmail(r.email().toLowerCase()).orElseThrow();
		return new AuthResponse(jwt.generateToken(u.getEmail()), "Bearer", u.getId(), u.getName(), u.getEmail());
	}

	public MessageResponse forgotPassword(ForgotPasswordRequest r) {
		AppUser u = users.findByEmail(r.email().toLowerCase())
				.orElseThrow(() -> new BadRequestException("No account found for this email"));
		tokens.findByUserId(u.getId()).ifPresent(tokens::delete);
		PasswordResetToken t = new PasswordResetToken();
		t.setUser(u);
		t.setToken(UUID.randomUUID().toString());
		t.setExpiresAt(LocalDateTime.now().plusMinutes(resetMinutes));
		tokens.save(t);
		// Demo assignment: expose the token so the reset flow can be tested without an
		// email provider.
		return new MessageResponse("Password reset token (demo only): " + t.getToken());
	}

	public MessageResponse resetPassword(ResetPasswordRequest r) {
		PasswordResetToken t = tokens.findByTokenAndUsedFalse(r.token())
				.orElseThrow(() -> new BadRequestException("Invalid or already used reset token"));
		if (t.getExpiresAt().isBefore(LocalDateTime.now()))
			throw new BadRequestException("Password reset token has expired");
		t.getUser().setPassword(encoder.encode(r.newPassword()));
		users.save(t.getUser());
		t.setUsed(true);
		tokens.save(t);
		return new MessageResponse("Password updated successfully");
	}
}
