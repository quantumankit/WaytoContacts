package com.smartcontacts.smartcontacts.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.smartcontacts.smartcontacts.controllers.services.UserService;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;
  
    @RequestMapping("/dashboard")
    public String userDashboard() {
        logger.info("User dashboard accessed");
        return "user/dashboard";
    }

    
    @RequestMapping("/profile")
    public String userProfile(Model model) {
        logger.info("User profile page accessed");
        return "user/profile";
    }


    // User add contacts page

    // User view contacts

    // User edit contact

    // User delete contact

    // User search Contact

}