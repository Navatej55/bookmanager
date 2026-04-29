package com.assignment.bookmanager.service;

import com.assignment.bookmanager.model.Book;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Book business logic.
 */
public interface BookService {

    /**
     * Retrieve all books.
     * @return list of all books
     */
    List<Book> findAll();

    /**
     * Find a book by its ID.
     * @param id the book's ID
     * @return Optional containing the book if found
     */
    Optional<Book> findById(Long id);

    /**
     * Save a new book to the database.
     * @param book the book to save
     * @return the saved book
     */
    Book save(Book book);

    /**
     * Update an existing book.
     * @param book the book with updated data
     * @return the updated book
     */
    Book update(Book book);

    /**
     * Retrieve all books with their authors using a custom INNER JOIN query.
     * @return list of books with author information
     */
    List<Book> findAllBooksWithAuthors();
}
