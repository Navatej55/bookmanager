package com.assignment.bookmanager.service;

import com.assignment.bookmanager.model.Author;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Author business logic.
 */
public interface AuthorService {

    /**
     * Retrieve all authors.
     * @return list of all authors
     */
    List<Author> findAll();

    /**
     * Find an author by their ID.
     * @param id the author's ID
     * @return Optional containing the author if found
     */
    Optional<Author> findById(Long id);

    /**
     * Save a new author to the database.
     * @param author the author to save
     * @return the saved author
     */
    Author save(Author author);

    /**
     * Update an existing author.
     * @param author the author with updated data
     * @return the updated author
     */
    Author update(Author author);
}
