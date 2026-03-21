package com.smartcontacts.smartcontacts.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;




@Controller
@RequestMapping("/user")
public class UserController {

    // User Dashbord page

    @RequestMapping(value = "/dashboard")
    public String userDashboard() {
        System.out.println("User dashboard");
        return "user/dashboard";
    }
    
    // User Profile 

    @RequestMapping(value = "/profile")
    public String userProfile() {
        System.out.println("User profile");
        return "user/profile";
    }

    // User add contacts page

    // User view contacts

    // User edit contact

    // User delete contact

    // User search Contact
}
