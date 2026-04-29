package com.assignment.bookmanager.controller;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.model.Book;
import com.assignment.bookmanager.service.AuthorService;
import com.assignment.bookmanager.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller for managing Book CRUD operations.
 * Handles HTTP requests and binds data between the model and JSP views.
 */
@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @Autowired
    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /** Display a list of all books. GET /books */
    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);
        return "book-list";
    }

    /** Show the form to create a new book. GET /books/new */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("pageTitle", "Add New Book");
        return "book-form";
    }

    /** Handle form submission to save a new book. POST /books/save */
    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult result, Model model,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", book.getId() == null ? "Add New Book" : "Edit Book");
            return "book-form";
        }
        try {
            if (book.getAuthor() != null && book.getAuthor().getId() != null) {
                Optional<Author> author = authorService.findById(book.getAuthor().getId());
                author.ifPresent(book::setAuthor);
            }
            bookService.save(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book saved successfully!");
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: A book with this ISBN already exists. Please use a different ISBN.");
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", "Add New Book");
            return "book-form";
        }
    }

    /** Show the form to edit an existing book. GET /books/edit/{id} */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Book> book = bookService.findById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", "Edit Book");
            return "book-form";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found with ID: " + id);
            return "redirect:/books";
        }
    }

    /** Handle the update request for an existing book. POST /books/update */
    @PostMapping("/update")
    public String updateBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult result, Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", "Edit Book");
            return "book-form";
        }
        try {
            if (book.getAuthor() != null && book.getAuthor().getId() != null) {
                Optional<Author> author = authorService.findById(book.getAuthor().getId());
                author.ifPresent(book::setAuthor);
            }
            bookService.update(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: A book with this ISBN already exists.");
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", "Edit Book");
            return "book-form";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }

    /** Display books with authors using a custom INNER JOIN query. GET /books/joined */
    @GetMapping("/joined")
    public String showBooksWithAuthors(Model model) {
        List<Book> booksWithAuthors = bookService.findAllBooksWithAuthors();
        model.addAttribute("books", booksWithAuthors);
        return "book-joined";
    }
}
