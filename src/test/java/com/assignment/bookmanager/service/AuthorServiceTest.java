package com.assignment.bookmanager.service;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AuthorServiceImpl using Mockito.
 */
@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = new Author("Author One", "one@email.com", "Bio 1");
        author1.setId(1L);

        author2 = new Author("Author Two", "two@email.com", "Bio 2");
        author2.setId(2L);
    }

    @Test
    @DisplayName("Should return all authors")
    void testFindAll() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        List<Author> result = authorService.findAll();

        assertEquals(2, result.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should find author by ID")
    void testFindById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));

        Optional<Author> result = authorService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Author One", result.get().getName());
        verify(authorRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should return empty when author not found")
    void testFindByIdNotFound() {
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Author> result = authorService.findById(999L);

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Should save a new author")
    void testSave() {
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author result = authorService.save(author1);

        assertNotNull(result);
        assertEquals("Author One", result.getName());
        verify(authorRepository, times(1)).save(author1);
    }

    @Test
    @DisplayName("Should update an existing author")
    void testUpdate() {
        Author updatedData = new Author("Updated Name", "updated@email.com", "Updated bio");
        updatedData.setId(1L);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));
        when(authorRepository.save(any(Author.class))).thenReturn(updatedData);

        Author result = authorService.update(updatedData);

        assertEquals("Updated Name", result.getName());
        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    @DisplayName("Should throw exception when updating non-existent author")
    void testUpdateNotFound() {
        Author nonExistent = new Author("Ghost", "ghost@email.com", "N/A");
        nonExistent.setId(999L);

        when(authorRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> authorService.update(nonExistent));
    }
}
