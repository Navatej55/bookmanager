package com.assignment.bookmanager.service;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.model.Book;
import com.assignment.bookmanager.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookServiceImpl using Mockito.
 */
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author testAuthor;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        testAuthor = new Author("Test Author", "test@email.com", "Bio");
        testAuthor.setId(1L);

        book1 = new Book("Book One", "978-0000000001", "Fiction", 9.99, LocalDate.of(2023, 1, 1), testAuthor);
        book1.setId(1L);

        book2 = new Book("Book Two", "978-0000000002", "Mystery", 14.99, LocalDate.of(2024, 6, 15), testAuthor);
        book2.setId(2L);
    }

    @Test
    @DisplayName("Should return all books")
    void testFindAll() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<Book> result = bookService.findAll();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should find book by ID")
    void testFindById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        Optional<Book> result = bookService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Book One", result.get().getTitle());
    }

    @Test
    @DisplayName("Should save a new book")
    void testSave() {
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        Book result = bookService.save(book1);

        assertNotNull(result);
        assertEquals("Book One", result.getTitle());
        verify(bookRepository, times(1)).save(book1);
    }

    @Test
    @DisplayName("Should update an existing book")
    void testUpdate() {
        Book updatedData = new Book("Updated Title", "978-9999999999", "Romance", 19.99, LocalDate.of(2025, 1, 1), testAuthor);
        updatedData.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        when(bookRepository.save(any(Book.class))).thenReturn(updatedData);

        Book result = bookService.update(updatedData);

        assertEquals("Updated Title", result.getTitle());
        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    @DisplayName("Should throw exception when updating non-existent book")
    void testUpdateNotFound() {
        Book nonExistent = new Book("Ghost", "000", "N/A", 0.01, null, testAuthor);
        nonExistent.setId(999L);

        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> bookService.update(nonExistent));
    }

    @Test
    @DisplayName("Should return books with authors from inner join query")
    void testFindAllBooksWithAuthors() {
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book1, book2));

        List<Book> result = bookService.findAllBooksWithAuthors();

        assertEquals(2, result.size());
        assertNotNull(result.get(0).getAuthor());
        assertEquals("Test Author", result.get(0).getAuthor().getName());
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }
}
