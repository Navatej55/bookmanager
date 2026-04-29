package com.assignment.bookmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for the home/landing page.
 */
@Controller
public class HomeController {

    /**
     * Display the home page with navigation links.
     * @return the home view name
     */
    @GetMapping("/")
    public String home() {
        return "home";
    }
}
