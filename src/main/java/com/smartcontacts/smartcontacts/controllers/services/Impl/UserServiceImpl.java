// package com.smartcontacts.smartcontacts.controllers.services.Impl;

// import java.util.List;
// import java.util.Optional;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.crypto.password.PasswordEncoder; 
// import org.springframework.stereotype.Service;

// import com.smartcontacts.smartcontacts.controllers.repositories.UserRepo; 
// import com.smartcontacts.smartcontacts.controllers.services.UserService;
// import com.smartcontacts.smartcontacts.entities.User;
// import com.smartcontacts.smartcontacts.helpers.AppConstants;
// import com.smartcontacts.smartcontacts.helpers.ResourceNotFoundException;

// @Service
// public class UserServiceImpl implements UserService {

//     private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

//     @Autowired
//     private UserRepo userRepo;

//     @Autowired
//     private PasswordEncoder passwordEncoder;

//     @Override
//     public User saveUser(User user) {

//         if (user.getPassword() != null) {
//             user.setPassword(passwordEncoder.encode(user.getPassword()));
//         }

//         user.setRolesList(List.of(AppConstants.ROLE_USER));

//         logger.info("Auth Provider: {}", user.getProvider());

//         return userRepo.save(user);
//     }

//     @Override
//     public Optional<User> getUserById(String id) {
//         return userRepo.findById(id);
//     }

//     @Override
//     public Optional<User> updateUser(User user) {

//         User user2 = userRepo.findById(user.getUserId())
//                 .orElseThrow(() -> new ResourceNotFoundException(
//                         "User not found with id " + user.getUserId()));

//         user2.setName(user.getName());
//         user2.setEmail(user.getEmail());

//         if (user.getPassword() != null && !user.getPassword().isEmpty()
//                 && !user.getPassword().startsWith("$2a$")) {

//             user2.setPassword(passwordEncoder.encode(user.getPassword()));
//         }

//         user2.setPhoneNumber(user.getPhoneNumber());
//         user2.setAbout(user.getAbout());
//         user2.setProfilePic(user.getProfilePic());
//         user2.setEnabled(user.isEnabled());
//         user2.setEmailVerified(user.isEmailVerified());
//         user2.setPhoneVerified(user.isPhoneVerified());

//         User saved = userRepo.save(user2);
//         return Optional.of(saved);
//     }

//     @Override
//     public void deleteUser(String id) {
//         User user2 = userRepo.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException(
//                         "User not found with id " + id));

//         userRepo.delete(user2);
//     }

//     @Override
//     public boolean isUserExist(String userId) {
//         return userRepo.existsById(userId);
//     }

//     @Override
//     public boolean isUserExistingByEmail(String email) {
//         return userRepo.existsByEmail(email);
//     }

//     @Override
//     public List<User> getAllUsers() {
//         return userRepo.findAll();
//     }

//     @Override
//     public User getUserByEmail(String email) {
//         return userRepo.findByEmail(email)
//                 .orElseThrow(() -> new ResourceNotFoundException(
//                         "User not found with email: " + email));
//     }
// }


package com.smartcontacts.smartcontacts.controllers.services.Impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.stereotype.Service;

import com.smartcontacts.smartcontacts.controllers.repositories.UserRepo; 
import com.smartcontacts.smartcontacts.controllers.services.UserService;
import com.smartcontacts.smartcontacts.entities.User;
import com.smartcontacts.smartcontacts.helpers.AppConstants;
import com.smartcontacts.smartcontacts.helpers.ResourceNotFoundException;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user) {

        if (user.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        user.setRolesList(List.of(AppConstants.ROLE_USER));

        logger.info("Auth Provider: {}", user.getProvider());

        return userRepo.save(user);
    }

    @Override
    public Optional<User> getUserById(String id) {
        return userRepo.findById(id);
    }

    @Override
    public Optional<User> updateUser(User user) {

        User user2 = userRepo.findById(user.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id " + user.getUserId()));

        user2.setName(user.getName());
        user2.setEmail(user.getEmail());

        if (user.getPassword() != null && !user.getPassword().isEmpty()
                && !user.getPassword().startsWith("$2a$")) {

            user2.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        user2.setPhoneNumber(user.getPhoneNumber());
        user2.setAbout(user.getAbout());
        user2.setProfilePic(user.getProfilePic());
        user2.setEnabled(user.isEnabled());
        user2.setEmailVerified(user.isEmailVerified());
        user2.setPhoneVerified(user.isPhoneVerified());

        User saved = userRepo.save(user2);
        return Optional.of(saved);
    }

    @Override
    public void deleteUser(String id) {
        User user2 = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id " + id));

        userRepo.delete(user2);
    }

    @Override
    public boolean isUserExist(String userId) {
        return userRepo.existsById(userId);
    }

    @Override
    public boolean isUserExistingByEmail(String email) {
        return userRepo.existsByEmail(email);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email));
    }
}
