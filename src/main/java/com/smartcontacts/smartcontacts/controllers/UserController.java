package com.smartcontacts.smartcontacts.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.smartcontacts.smartcontacts.controllers.services.UserService;
import com.smartcontacts.smartcontacts.entities.User;

import com.smartcontacts.smartcontacts.helpers.Helper; 
 
@Controller
@RequestMapping("/user")
public class UserController {

    private Logger logger = LoggerFactory.getLogger(UserController.class);

     @Autowired
    private UserService userService;

    // public void addLoggedInUserInformation(Model model, Authentication authentication)

    @ModelAttribute
    public void addLoggedInUserInformation(Model model, Authentication authentication) {

        String username = Helper.getEmailOfLoggedInUser(authentication);

        logger.info("Logged in user email:{} " + username);

        User user = userService.getUserByEmail(username);

        System.out.println(user.getName());
        System.out.println(user.getEmail());

        model.addAttribute("loggedInUser", user);
    }

    // User Dashbord page

    @RequestMapping(value = "/dashboard")
    public String userDashboard() {
        System.out.println("User dashboard");
        return "user/dashboard";
    }
    
   
    // User Profile 

    @RequestMapping(value = "/profile")
    public String userProfile(Model model, Authentication authentication) {
        // String name = principal.getName();
        System.out.println("User profile");


        String username = Helper.getEmailOfLoggedInUser(authentication);

        logger.info("Logged in user email:{} " + username);

        System.out.println(user.getName());
        System.out.println(user.getEmail());

        model.addAllAttributes("loggedInUser", user);


        return "user/profile";
    }

    // User add contacts page

    // User view contacts

    // User edit contact

    // User delete contact

    // User search Contact
}
