package com.example.incidentmanagement.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	private final JwtService jwtService;
	private final CustomUserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		if (header != null && header.startsWith("Bearer ")
				&& SecurityContextHolder.getContext().getAuthentication() == null) {
			String token = header.substring(7);
			try {
				String email = jwtService.extractUsername(token);
				UserDetails user = userDetailsService.loadUserByUsername(email);
				if (jwtService.isValid(token, user.getUsername())) {
					var auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
					auth.setDetails(request.getRemoteAddr());
					SecurityContextHolder.getContext().setAuthentication(auth);
				}
			} catch (RuntimeException ignored) {
			}
		}
		chain.doFilter(request, response);
	}
}
