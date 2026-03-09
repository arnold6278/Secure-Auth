package com.secureauth.repository;

import com.secureauth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * UserRepository provides database operations for User entities.
 * JpaRepository automatically provides: save(), findById(), findAll(), delete(), etc.
 * We only need to declare custom queries like findByEmail.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find a user by their email address.
     * Spring Data JPA automatically implements this based on the method name.
     * @param email the email to search for
     * @return Optional containing the user if found, empty otherwise
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if a user exists with the given email.
     * Useful for registration validation to prevent duplicate emails.
     * @param email the email to check
     * @return true if a user exists with this email, false otherwise
     */
    boolean existsByEmail(String email);
}
