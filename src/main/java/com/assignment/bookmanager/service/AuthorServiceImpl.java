package com.assignment.bookmanager.service;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of AuthorService.
 * Handles business logic for Author entity operations.
 */
@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public Author update(Author author) {
        // Verify the author exists before updating
        Optional<Author> existingAuthor = authorRepository.findById(author.getId());
        if (existingAuthor.isPresent()) {
            Author updated = existingAuthor.get();
            updated.setName(author.getName());
            updated.setEmail(author.getEmail());
            updated.setBiography(author.getBiography());
            return authorRepository.save(updated);
        } else {
            throw new RuntimeException("Author not found with id: " + author.getId());
        }
    }
}
