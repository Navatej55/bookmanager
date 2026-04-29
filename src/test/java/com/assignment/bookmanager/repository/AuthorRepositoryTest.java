package com.assignment.bookmanager.repository;

import com.assignment.bookmanager.model.Author;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for AuthorRepository.
 * Uses @DataJpaTest which configures an in-memory H2 database for testing.
 */
@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        authorRepository.deleteAll();
        testAuthor = new Author("Test Author", "test@email.com", "A test biography.");
        testAuthor = authorRepository.save(testAuthor);
    }

    @Test
    @DisplayName("Should save an author successfully")
    void testSaveAuthor() {
        Author newAuthor = new Author("New Author", "new@email.com", "New bio");
        Author saved = authorRepository.save(newAuthor);

        assertNotNull(saved.getId());
        assertEquals("New Author", saved.getName());
        assertEquals("new@email.com", saved.getEmail());
    }

    @Test
    @DisplayName("Should find all authors")
    void testFindAllAuthors() {
        authorRepository.save(new Author("Author 2", "author2@email.com", "Bio 2"));
        List<Author> authors = authorRepository.findAll();

        assertEquals(2, authors.size());
    }

    @Test
    @DisplayName("Should find author by ID")
    void testFindById() {
        Optional<Author> found = authorRepository.findById(testAuthor.getId());

        assertTrue(found.isPresent());
        assertEquals("Test Author", found.get().getName());
    }

    @Test
    @DisplayName("Should return empty when author not found by ID")
    void testFindByIdNotFound() {
        Optional<Author> found = authorRepository.findById(999L);
        assertFalse(found.isPresent());
    }

    @Test
    @DisplayName("Should find author by email")
    void testFindByEmail() {
        Author found = authorRepository.findByEmail("test@email.com");

        assertNotNull(found);
        assertEquals("Test Author", found.getName());
    }

    @Test
    @DisplayName("Should update an author")
    void testUpdateAuthor() {
        testAuthor.setName("Updated Name");
        testAuthor.setBiography("Updated bio");
        Author updated = authorRepository.save(testAuthor);

        assertEquals("Updated Name", updated.getName());
        assertEquals("Updated bio", updated.getBiography());
    }
}
