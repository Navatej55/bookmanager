package com.assignment.bookmanager.repository;

import com.assignment.bookmanager.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Author entity.
 * Extends JpaRepository to provide standard CRUD operations.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find an author by their email address.
     * @param email the email to search for
     * @return the Author with the given email, or null
     */
    Author findByEmail(String email);
}
