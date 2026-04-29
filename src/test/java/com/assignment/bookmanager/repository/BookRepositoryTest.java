package com.assignment.bookmanager.repository;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BookRepository.
 * Tests standard CRUD and custom INNER JOIN query.
 */
@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;
    private Book testBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        testAuthor = new Author("Test Author", "test@email.com", "Bio");
        testAuthor = authorRepository.save(testAuthor);

        testBook = new Book("Test Book", "978-0000000001", "Fiction", 9.99, LocalDate.of(2023, 1, 1), testAuthor);
        testBook = bookRepository.save(testBook);
    }

    @Test
    @DisplayName("Should save a book successfully")
    void testSaveBook() {
        Book newBook = new Book("New Book", "978-0000000002", "Mystery", 14.99, LocalDate.of(2024, 6, 15), testAuthor);
        Book saved = bookRepository.save(newBook);

        assertNotNull(saved.getId());
        assertEquals("New Book", saved.getTitle());
        assertEquals("978-0000000002", saved.getIsbn());
    }

    @Test
    @DisplayName("Should find all books")
    void testFindAllBooks() {
        bookRepository.save(new Book("Book 2", "978-0000000003", "Romance", 11.99, LocalDate.of(2022, 3, 10), testAuthor));
        List<Book> books = bookRepository.findAll();

        assertEquals(2, books.size());
    }

    @Test
    @DisplayName("Should find book by ID")
    void testFindById() {
        Optional<Book> found = bookRepository.findById(testBook.getId());

        assertTrue(found.isPresent());
        assertEquals("Test Book", found.get().getTitle());
    }

    @Test
    @DisplayName("Should find books with authors using INNER JOIN custom query")
    void testFindAllBooksWithAuthors() {
        List<Book> booksWithAuthors = bookRepository.findAllBooksWithAuthors();

        assertFalse(booksWithAuthors.isEmpty());
        assertEquals(1, booksWithAuthors.size());
        assertNotNull(booksWithAuthors.get(0).getAuthor());
        assertEquals("Test Author", booksWithAuthors.get(0).getAuthor().getName());
    }

    @Test
    @DisplayName("Should find books by genre")
    void testFindByGenre() {
        List<Book> fictionBooks = bookRepository.findByGenre("Fiction");

        assertEquals(1, fictionBooks.size());
        assertEquals("Test Book", fictionBooks.get(0).getTitle());
    }

    @Test
    @DisplayName("Should update a book")
    void testUpdateBook() {
        testBook.setTitle("Updated Title");
        testBook.setPrice(19.99);
        Book updated = bookRepository.save(testBook);

        assertEquals("Updated Title", updated.getTitle());
        assertEquals(19.99, updated.getPrice());
    }
}
