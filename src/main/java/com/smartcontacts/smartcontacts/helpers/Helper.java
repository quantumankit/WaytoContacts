package com.smartcontacts.smartcontacts.helpers;

import java.security.Principal;

import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;


public class Helper {

    public static String getEmailOfLoggedlnUser(Principal principal){

        if (principal instanceof OAuth2AuthenticatedPrincipal){

        

        //sign with GOOGLE
        } else{
            return principal.getName();
        }
        return"";
    }
}
