package com.smartcontacts.smartcontacts.config;

import com.smartcontacts.smartcontacts.entities.Providers;
import com.smartcontacts.smartcontacts.entities.User;
import com.smartcontacts.smartcontacts.helpers.AppConstants;
import com.smartcontacts.smartcontacts.controllers.repositories.UserRepo; // ✅ FIXED

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class OAuthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(OAuthAuthenticationSuccessHandler.class);

    @Autowired
    private UserRepo userRepo;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        var oauthUser =
                (org.springframework.security.oauth2.core.user.OAuth2User) authentication.getPrincipal();

        String name = oauthUser.getAttribute("name");
        String email = oauthUser.getAttribute("email") != null
                ? oauthUser.getAttribute("email") : "Unknown";
        String picture = oauthUser.getAttribute("picture") != null
                ? oauthUser.getAttribute("picture") : "";

        logger.info("OAuth login success: {}", email);

        User existingUser = userRepo.findByEmail(email).orElse(null);

        if (existingUser == null) {

            User newUser = new User();

            newUser.setUserId(UUID.randomUUID().toString());
            newUser.setEmail(email);
            newUser.setName(name);
            newUser.setProfilePic(picture);

            // ✅ Better handling
            newUser.setPassword(null);

            newUser.setProvider(Providers.GOOGLE);

            String providerId = oauthUser.getAttribute("sub") != null
                    ? oauthUser.getAttribute("sub")
                    : oauthUser.getName();

            newUser.setProviderUserId(providerId);

            newUser.setEnabled(true);
            newUser.setEmailVerified(true);
            newUser.setRolesList(List.of(AppConstants.ROLE_USER));
            newUser.setAbout("Account created via Google OAuth");

            userRepo.save(newUser);

            logger.info("New user created: {}", email);
        } else {
            logger.info("Existing user logged in: {}", email);
        }

        response.sendRedirect("/user/dashboard");
    }
}