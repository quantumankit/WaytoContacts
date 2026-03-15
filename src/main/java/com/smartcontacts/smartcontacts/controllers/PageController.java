package com.smartcontacts.smartcontacts.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.smartcontacts.smartcontacts.controllers.forms.UserForm;

@Controller
public class PageController {

    @RequestMapping("/home")
    public String home(Model model) {

        System.out.println("Home page handler");

        model.addAttribute("message", "Welcome to Smart Contacts!");
        model.addAttribute("title", "Home Page");
        model.addAttribute("description", "Manage your contacts easily.");
        model.addAttribute("githubRepo", "https://github.com/ankitraj805173");
        model.addAttribute("work", "Software Engineer");

        return "home";
    }

    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("title", "About Page");
        return "about";
    }

    @GetMapping("/services")
    public String servicesPage(Model model) {
        model.addAttribute("title", "Services Page");
        return "services";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {

        UserForm userForm = new UserForm();
        // Default values can be set here if needed

        // userForm.setName("John Doe");
        // userForm.setEmail("john.doe@example.com");
        // userForm.setPassword("password123");
        // userForm.setPhoneNumber("123-456-7890");
        // userForm.setAbout("I am a software engineer.");

        model.addAttribute("userForm", userForm);
        return "register";
    }

    // Processing the registration form submission
    
    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String registerUser() {


        System.out.println("Registration handler called");
        // Registration logic will go here
        return "redirect:/register";
    }
}
