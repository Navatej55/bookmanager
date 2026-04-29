package com.assignment.bookmanager.config;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.model.Book;
import com.assignment.bookmanager.repository.AuthorRepository;
import com.assignment.bookmanager.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * DataSeeder populates the database with 10 Authors and 10 Books on application startup.
 * Implements CommandLineRunner to execute after the Spring context is initialized.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Autowired
    public DataSeeder(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only seed if the database is empty
        if (authorRepository.count() > 0) {
            return;
        }

        // Create 10 Authors
        Author author1 = new Author("George Orwell", "george.orwell@email.com", "English novelist and essayist, known for Animal Farm and 1984.");
        Author author2 = new Author("Jane Austen", "jane.austen@email.com", "English novelist known for her six major novels including Pride and Prejudice.");
        Author author3 = new Author("Mark Twain", "mark.twain@email.com", "American writer, humorist, and lecturer, known as the father of American literature.");
        Author author4 = new Author("Virginia Woolf", "virginia.woolf@email.com", "English writer and modernist literary pioneer.");
        Author author5 = new Author("Ernest Hemingway", "ernest.hemingway@email.com", "American novelist and short-story writer, Nobel Prize winner in Literature.");
        Author author6 = new Author("Agatha Christie", "agatha.christie@email.com", "English writer known for her detective novels and short story collections.");
        Author author7 = new Author("Leo Tolstoy", "leo.tolstoy@email.com", "Russian writer regarded as one of the greatest authors of all time.");
        Author author8 = new Author("Maya Angelou", "maya.angelou@email.com", "American poet, memoirist, and civil rights activist.");
        Author author9 = new Author("Charles Dickens", "charles.dickens@email.com", "English writer and social critic, created some of the world's best-known fictional characters.");
        Author author10 = new Author("Toni Morrison", "toni.morrison@email.com", "American novelist and Nobel Prize winner in Literature.");

        authorRepository.save(author1);
        authorRepository.save(author2);
        authorRepository.save(author3);
        authorRepository.save(author4);
        authorRepository.save(author5);
        authorRepository.save(author6);
        authorRepository.save(author7);
        authorRepository.save(author8);
        authorRepository.save(author9);
        authorRepository.save(author10);

        // Create 10 Books (linked to authors)
        bookRepository.save(new Book("1984", "978-0451524935", "Dystopian Fiction", 12.99, LocalDate.of(1949, 6, 8), author1));
        bookRepository.save(new Book("Pride and Prejudice", "978-0141439518", "Romance", 9.99, LocalDate.of(1813, 1, 28), author2));
        bookRepository.save(new Book("Adventures of Huckleberry Finn", "978-0486280615", "Adventure", 7.50, LocalDate.of(1884, 12, 10), author3));
        bookRepository.save(new Book("Mrs Dalloway", "978-0156628709", "Modernist", 11.49, LocalDate.of(1925, 5, 14), author4));
        bookRepository.save(new Book("The Old Man and the Sea", "978-0684801223", "Literary Fiction", 10.99, LocalDate.of(1952, 9, 1), author5));
        bookRepository.save(new Book("Murder on the Orient Express", "978-0062693662", "Mystery", 13.99, LocalDate.of(1934, 1, 1), author6));
        bookRepository.save(new Book("War and Peace", "978-0199232765", "Historical Fiction", 15.99, LocalDate.of(1869, 1, 1), author7));
        bookRepository.save(new Book("I Know Why the Caged Bird Sings", "978-0345514400", "Autobiography", 14.49, LocalDate.of(1969, 1, 1), author8));
        bookRepository.save(new Book("A Tale of Two Cities", "978-0141439600", "Historical Fiction", 8.99, LocalDate.of(1859, 4, 30), author9));
        bookRepository.save(new Book("Beloved", "978-1400033416", "Historical Fiction", 13.49, LocalDate.of(1987, 9, 2), author10));

        System.out.println("=== Database seeded with 10 Authors and 10 Books ===");
    }
}
