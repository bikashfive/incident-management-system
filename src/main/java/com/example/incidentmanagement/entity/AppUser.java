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
@Table(name = "users", uniqueConstraints = { @UniqueConstraint(columnNames = "email"),
		@UniqueConstraint(columnNames = "phone_number") })
@Getter
@Setter
@NoArgsConstructor
public class AppUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, length = 100)
	private String name;
	@Column(nullable = false, unique = true, length = 150)
	private String email;
	@Column(name = "phone_number", nullable = false, unique = true, length = 20)
	private String phoneNumber;
	@Column(nullable = false)
	private String password;
	@Column(length = 500)
	private String address;
	@Column(length = 12)
	private String pinCode;
	private String city;
	private String country;
	@Column(nullable = false)
	private String role = "ROLE_USER";
	private LocalDateTime createdAt = LocalDateTime.now();
}
