package com.docencia.tutorial01.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("title", "Online Store");
        model.addAttribute("subtitle", "A Spring Boot EAFIT App");
        return "home/index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About Us - Online Store");
        model.addAttribute("subtitle", "About Us");
        model.addAttribute("description", "This is an about page ...");
        model.addAttribute("author", "Developed by: Your Name");
        return "home/about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contact Us - Online Store");
        model.addAttribute("subtitle", "Contact Us");
        model.addAttribute("email", "info@onlinestorecolombia.com");
        model.addAttribute("address", "123 Avenue, Medellín, Colombia");
        model.addAttribute("phone", "+57 (604) 123-4567");
        return "home/contact";
    }
}