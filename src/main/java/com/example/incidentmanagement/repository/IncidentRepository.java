package com.example.incidentmanagement.repository;

import com.example.incidentmanagement.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public interface IncidentRepository extends JpaRepository<Incident, Long> {
	Optional<Incident> findByIncidentIdAndReporterId(String incidentId, Long reporterId);

	List<Incident> findAllByReporterIdOrderByReportedAtDesc(Long reporterId);

	boolean existsByIncidentId(String incidentId);
}
