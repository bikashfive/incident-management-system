package com.example.incidentmanagement.security;

import com.example.incidentmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */


@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	private final UserRepository users;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		var u = users.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
		return User.withUsername(u.getEmail()).password(u.getPassword()).authorities(u.getRole()).build();
	}
}
