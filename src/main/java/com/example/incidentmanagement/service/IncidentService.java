package com.example.incidentmanagement.service;

import com.example.incidentmanagement.dto.*;
import com.example.incidentmanagement.entity.*;
import com.example.incidentmanagement.exception.*;
import com.example.incidentmanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Year;
import java.util.*;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

@Service
@RequiredArgsConstructor
public class IncidentService {
	private final IncidentRepository incidents;
	private final UserRepository users;

	private AppUser currentUser(String email) {
		return users.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

	@Transactional
	public IncidentResponse create(String email, IncidentRequest r) {
		AppUser u = currentUser(email);
		Incident i = new Incident();
		i.setIncidentId(generateIncidentId());
		i.setIncidentType(r.incidentType());
		i.setPersonName(r.personName());
		i.setPersonEmail(r.personEmail());
		i.setPersonPhone(r.personPhone());
		i.setDetails(r.details());
		i.setPriority(r.priority());
		i.setStatus(r.status());
		i.setReporter(u);
		return toResponse(incidents.save(i));
	}

	@Transactional(readOnly = true)
	public List<IncidentResponse> getAll(String email) {
		return incidents.findAllByReporterIdOrderByReportedAtDesc(currentUser(email).getId()).stream()
				.map(this::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public IncidentResponse getOne(String email, String id) {
		return toResponse(findOwned(email, id));
	}

	@Transactional
	public IncidentResponse update(String email, String id, IncidentRequest r) {
		Incident i = findOwned(email, id);
		if (i.getStatus() == IncidentStatus.CLOSED)
			throw new BadRequestException("Closed incidents cannot be edited");
		i.setIncidentType(r.incidentType());
		i.setPersonName(r.personName());
		i.setPersonEmail(r.personEmail());
		i.setPersonPhone(r.personPhone());
		i.setDetails(r.details());
		i.setPriority(r.priority());
		i.setStatus(r.status());
		return toResponse(incidents.save(i));
	}

	@Transactional(readOnly = true)
	public Map<String, String> lookupReporter(String email, String personEmail) {
		AppUser u = currentUser(email);
		return incidents.findAllByReporterIdOrderByReportedAtDesc(u.getId()).stream()
				.filter(i -> personEmail.equalsIgnoreCase(Objects.toString(i.getPersonEmail(), ""))).findFirst()
				.map(i -> {
					Map<String, String> m = new LinkedHashMap<>();
					m.put("personName", i.getPersonName());
					m.put("personEmail", i.getPersonEmail());
					m.put("personPhone", i.getPersonPhone());
					return m;
				}).orElseThrow(() -> new ResourceNotFoundException("No previous reporter information found"));
	}

	private Incident findOwned(String email, String id) {
		return incidents.findByIncidentIdAndReporterId(id, currentUser(email).getId())
				.orElseThrow(() -> new ResourceNotFoundException("Incident not found"));
	}

	private String generateIncidentId() {
		for (int attempt = 0; attempt < 100; attempt++) {
			int n = 10000 + new Random().nextInt(90000);
			String id = "RMG" + n + Year.now().getValue();
			if (!incidents.existsByIncidentId(id))
				return id;
		}
		throw new IllegalStateException("Unable to generate a unique incident ID; please retry");
	}

	private IncidentResponse toResponse(Incident i) {
		return new IncidentResponse(i.getId(), i.getIncidentId(), i.getIncidentType(), i.getPersonName(),
				i.getPersonEmail(), i.getPersonPhone(), i.getReporter().getName(), i.getDetails(), i.getReportedAt(),
				i.getPriority(), i.getStatus());
	}
}
