package com.smartcontacts.smartcontacts.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.smartcontacts.smartcontacts.controllers.forms.UserForm;
import com.smartcontacts.smartcontacts.controllers.services.UserService;
import com.smartcontacts.smartcontacts.entities.User;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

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
        model.addAttribute("userForm", userForm);

        return "register";
    }

    // ✅ Fixed Registration Handler
    @PostMapping("/do-register")
    public String registerUser(@ModelAttribute UserForm userForm) {

        System.out.println("Registration handler called");

        try {
            User user = new User();

            user.setName(userForm.getName());
            user.setEmail(userForm.getEmail());
            user.setPassword(userForm.getPassword());
            user.setAbout(userForm.getAbout());
            user.setPhoneNumber(userForm.getPhoneNumber());

            // Default values
            user.setProfilePic("https://static.vecteezy.com/system/resources/thumbnails/009/734/564/small/default-avatar-profile-icon-of-social-media-user-vector.jpg");
            user.setEnabled(true);
            user.setEmailVerified(false);
            user.setPhoneVerified(false);
            user.setProvider("SELF");
            user.setProviderId(null);

            userService.saveUser(user);

            System.out.println("User registered successfully: " + user.getEmail());

        } catch (Exception e) {
            e.printStackTrace(); // VERY IMPORTANT for debugging
        }

        return "redirect:/register";
    }
}