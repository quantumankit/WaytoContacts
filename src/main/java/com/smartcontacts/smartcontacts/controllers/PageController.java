package com.smartcontacts.smartcontacts.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


import com.smartcontacts.smartcontacts.controllers.forms.UserForm;
import com.smartcontacts.smartcontacts.controllers.services.UserService;
import com.smartcontacts.smartcontacts.entities.User;
import com.smartcontacts.smartcontacts.helpers.Message;
import com.smartcontacts.smartcontacts.helpers.MessageType;


import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
// import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index(){
        return "redirect:/home";
    }
    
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
    public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session ) {
        System.out.println("Processing registration");

        // Fetch form data
        // UserForm
        System.out.println(userForm);

        // Validation from data
        if (rBindingResult.hasErrors()){
            return "register";
        }


        // UserService

        // // UserForm --> User
        // User user = User.builder()
        // .name(userForm.getName())
        // .email(userForm.getEmail())
        // .password(userForm.getPassword())
        // .phoneNumber(userForm.getPhoneNumber())
        // .about(userForm.getAbout())
        // .profilePic("https://static.vecteezy.com/system/resources/thumbnails/009/734/564/small/default-avatar-profile-icon-of-social-media-user-vector.jpg") // Set a default profile picture
        // .build();

        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setProfilePic("https://static.vecteezy.com/system/resources/thumbnails/009/734/564/small/default-avatar-profile-icon-of-social-media-user-vector.jpg");
        

        User savedUser = userService.saveUser(user);

        System.out.println("User registered successfully: " );

        // message = "Registration Successful"

        //add the message:

        Message message = Message.builder().content("Registration Successful").type(MessageType.green).build();

        session.setAttribute("message", message);


        // System.out.println("Registration handler called");
        // Registration logic will go here
        return "redirect:/register";
    }
}
