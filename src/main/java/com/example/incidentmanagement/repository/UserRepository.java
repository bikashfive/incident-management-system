package com.example.incidentmanagement.repository;

import com.example.incidentmanagement.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public interface UserRepository extends JpaRepository<AppUser, Long> {
	Optional<AppUser> findByEmail(String email);

	boolean existsByEmail(String email);

	boolean existsByPhoneNumber(String phoneNumber);
}
