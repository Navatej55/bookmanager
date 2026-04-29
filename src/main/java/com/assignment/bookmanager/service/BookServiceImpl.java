package com.assignment.bookmanager.service;

import com.assignment.bookmanager.model.Book;
import com.assignment.bookmanager.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of BookService.
 * Handles business logic for Book entity operations.
 */
@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book update(Book book) {
        // Verify the book exists before updating
        Optional<Book> existingBook = bookRepository.findById(book.getId());
        if (existingBook.isPresent()) {
            Book updated = existingBook.get();
            updated.setTitle(book.getTitle());
            updated.setIsbn(book.getIsbn());
            updated.setGenre(book.getGenre());
            updated.setPrice(book.getPrice());
            updated.setPublishedDate(book.getPublishedDate());
            updated.setAuthor(book.getAuthor());
            return bookRepository.save(updated);
        } else {
            throw new RuntimeException("Book not found with id: " + book.getId());
        }
    }

    @Override
    public List<Book> findAllBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }
}
