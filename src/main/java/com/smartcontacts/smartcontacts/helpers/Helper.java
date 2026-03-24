package com.smartcontacts.smartcontacts.helpers;

import org.springframework.security.core.Authentication;
// import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;


public class Helper {

    public static String getEmailOfLoggedlnUser(Authentication authentication){

        // AuthenticationPrincipal principal = (AuthenticationPrincipal)authentication.getPrincipal();

        if (authentication instanceof OAuth2AuthenticatedPrincipal){

            var aOAuthenticationToken = (OAuth2AuthenticationToken)authentication;
            var clientId = aOAuthenticationToken.getAuthorizedClientRegistrationId();

            var oauth2User = (OAuth2User)authentication.getPrincipal();
            String username = "";

            if(clientId.equalsIgnoreCase("google"))
            {
                 //sign with GOOGLE
                 System.out.println("Getting email from google");
                 username = oauth2User.getAttribute("email");

            }
            return username;


        } else{
            System.out.println("Getting data from local database");
            return authentication.getName();
        }
        return"";
    }
}
