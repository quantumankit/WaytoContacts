package com.smartcontacts.smartcontacts.helpers;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;

public class Helper {

    public static String getEmailOfLoggedInUser(Authentication authentication){

        if (authentication == null) {
            return null;
        }

        
        if (authentication instanceof OAuth2AuthenticationToken){

            OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
            String clientId = token.getAuthorizedClientRegistrationId();

            OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();

            if(clientId.equalsIgnoreCase("google")){
                System.out.println("Getting email from Google");
                return oauth2User.getAttribute("email");
            }

            
            return oauth2User.getAttribute("email");
        }

       
        System.out.println("Getting data from local database");
        return authentication.getName();
    }
}