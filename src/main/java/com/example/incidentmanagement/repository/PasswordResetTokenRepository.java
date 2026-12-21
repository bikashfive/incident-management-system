package com.example.incidentmanagement.repository;

import com.example.incidentmanagement.entity.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * 
 * @author Bikas Kumar
 * @created 21-Dec-2026
 *
 */

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
	Optional<PasswordResetToken> findByTokenAndUsedFalse(String token);

	Optional<PasswordResetToken> findByUserId(Long userId);
}
