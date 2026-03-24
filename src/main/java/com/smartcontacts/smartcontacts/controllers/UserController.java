package com.smartcontacts.smartcontacts.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.smartcontacts.smartcontacts.helpers.Helper;

@Controller
@RequestMapping("/user")
public class UserController {

    private Logger logger = LoggerFactory.getLogger(UserController.class);

    // User Dashbord page

    @RequestMapping(value = "/dashboard")
    public String userDashboard() {
        System.out.println("User dashboard");
        return "user/dashboard";
    }
    
    // User Profile 

    @RequestMapping(value = "/profile")
    public String userProfile(Authentication authentication) {
        // String name = principal.getName();

        String username =  Helper.getEmailOfLoggedlnUser(authentication);

        logger.info("User logged in: {}", username);

        System.out.println("User profile");
        return "user/profile";
    }

    // User add contacts page

    // User view contacts

    // User edit contact

    // User delete contact

    // User search Contact
}
