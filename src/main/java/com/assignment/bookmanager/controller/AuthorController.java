package com.assignment.bookmanager.controller;

import com.assignment.bookmanager.model.Author;
import com.assignment.bookmanager.service.AuthorService;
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
 * Controller for managing Author CRUD operations.
 * Handles HTTP requests and binds data between the model and JSP views.
 */
@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /** Display a list of all authors. GET /authors */
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.findAll();
        model.addAttribute("authors", authors);
        return "author-list";
    }

    /** Show the form to create a new author. GET /authors/new */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "author-form";
    }

    /** Handle form submission to save a new author. POST /authors/save */
    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                             BindingResult result, Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", author.getId() == null ? "Add New Author" : "Edit Author");
            return "author-form";
        }
        try {
            authorService.save(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author saved successfully!");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: An author with this email already exists. Please use a different email.");
            model.addAttribute("pageTitle", "Add New Author");
            return "author-form";
        }
    }

    /** Show the form to edit an existing author. GET /authors/edit/{id} */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Author> author = authorService.findById(id);
        if (author.isPresent()) {
            model.addAttribute("author", author.get());
            model.addAttribute("pageTitle", "Edit Author");
            return "author-form";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Author not found with ID: " + id);
            return "redirect:/authors";
        }
    }

    /** Handle the update request for an existing author. POST /authors/update */
    @PostMapping("/update")
    public String updateAuthor(@Valid @ModelAttribute("author") Author author,
                               BindingResult result, Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Author");
            return "author-form";
        }
        try {
            authorService.update(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: An author with this email already exists.");
            model.addAttribute("pageTitle", "Edit Author");
            return "author-form";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }
}
