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
@Table(name = "incidents", uniqueConstraints = @UniqueConstraint(columnNames = "incident_id"))
@Getter
@Setter
@NoArgsConstructor
public class Incident {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "incident_id", nullable = false, unique = true, length = 30)
	private String incidentId;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private IncidentType incidentType;
	@Column(nullable = false, length = 120)
	private String personName;
	@Column(length = 150)
	private String personEmail;
	@Column(length = 20)
	private String personPhone;
	@Column(nullable = false, length = 1000)
	private String details;
	@Column(nullable = false)
	private LocalDateTime reportedAt;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Priority priority;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private IncidentStatus status;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "reporter_user_id")
	private AppUser reporter;

	@PrePersist
	void onCreate() {
		if (reportedAt == null)
			reportedAt = LocalDateTime.now();
	}
}
