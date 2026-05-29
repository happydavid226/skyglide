package com.dp.skyglide.user.repository;

import com.dp.skyglide.user.model.Role;
import com.dp.skyglide.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for User entity.
 * Handles database operations for users.
 */
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByAirlineIdAndRole(Long airlineId, Role role);
}
