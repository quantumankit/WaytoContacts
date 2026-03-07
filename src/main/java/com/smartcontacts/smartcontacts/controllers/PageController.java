package com.smartcontacts.smartcontacts.controllers;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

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

    // about route
    @RequestMapping("/about")
    public String aboutPage(Model model) {
        System.out.println("About page handler");
        model.addAttribute("title", "About Page");
        return "about";
    }

    // services route
    @RequestMapping("/services")
    public String servicesPage(Model model) {   
        System.out.println("Services page handler");
        model.addAttribute("title", "Services Page");
        return "services";
    }
}
