package com.example.incidentmanagement.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PasswordResetToken {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, unique = true)
	private String token;
	@OneToOne(optional = false)
	@JoinColumn(name = "user_id", unique = true)
	private AppUser user;
	@Column(nullable = false)
	private LocalDateTime expiresAt;
	private boolean used = false;
}
