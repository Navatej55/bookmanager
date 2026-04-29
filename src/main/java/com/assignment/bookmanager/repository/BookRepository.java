package com.assignment.bookmanager.repository;

import com.assignment.bookmanager.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository to provide standard CRUD operations.
 * Includes a custom query method performing an INNER JOIN with Author.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Custom query to perform an INNER JOIN between Book and Author entities.
     * Returns all books along with their associated author information.
     * @return list of Books with their Authors eagerly loaded
     */
    @Query("SELECT b FROM Book b INNER JOIN b.author a")
    List<Book> findAllBooksWithAuthors();

    /**
     * Find books by genre.
     * @param genre the genre to search for
     * @return list of Books matching the genre
     */
    List<Book> findByGenre(String genre);

    /**
     * Find books by author id.
     * @param authorId the author's ID
     * @return list of Books by the given author
     */
    List<Book> findByAuthorId(Long authorId);
}
