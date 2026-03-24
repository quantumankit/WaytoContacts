package com.smartcontacts.smartcontacts.controllers;

import java.security.Principal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    public String userProfile(Principal principal) {
        // String name = principal.getName();

        String username =  Helper.getEmailOfLoggedlnUser(principal);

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
