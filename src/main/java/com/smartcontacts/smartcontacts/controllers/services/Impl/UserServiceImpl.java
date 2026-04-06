// package com.smartcontacts.smartcontacts.controllers.services.Impl;

// import java.util.List;
// import java.util.Optional;
// import java.util.UUID;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.crypto.password.PasswordEncoder; // ✅ FIX
// import org.springframework.stereotype.Service;

// import com.smartcontacts.smartcontacts.controllers.repositories.UserRepo; // ✅ FIX
// import com.smartcontacts.smartcontacts.controllers.services.UserService;
// import com.smartcontacts.smartcontacts.entities.User;
// import com.smartcontacts.smartcontacts.helpers.AppConstants;
// import com.smartcontacts.smartcontacts.helpers.ResourceNotFoundException;

// @Service
// public class UserServiceImpl implements UserService {

//     @Autowired
//     private UserRepo userRepo;

//     @Autowired
//     private PasswordEncoder passwordEncoder;

//     private Logger logger = LoggerFactory.getLogger(this.getClass());

//     @Override
//     public User saveUser(User user) {
//         // 🔐 encode password before saving
//         String userId = UUID.randomUUID().toString();
//         user.setUserId(userId);
//         user.setPassword(passwordEncoder.encode(user.getPassword()));

//         user.setRolesList(List.of(AppConstants.ROLE_USER));

//         logger.info(user.getProvider().toString());

//         return userRepo.save(user);
//     }

//     @Override
//     public Optional<User> getUserById(String id) {
//         return userRepo.findById(id);
//     }

//     @Override
//     public Optional<User> updatUser(User user) { // ✅ FIXED NAME

//         User user2 = userRepo.findById(user.getUserId())
//                 .orElseThrow(() -> new ResourceNotFoundException("User not found with id "));

//         user2.setName(user.getName());
//         user2.setEmail(user.getEmail());

//         // 🔐 encode only if password changed
//         if (user.getPassword() != null && !user.getPassword().isEmpty()) {
//             user2.setPassword(passwordEncoder.encode(user.getPassword()));
//         }

//         user2.setPhoneNumber(user.getPhoneNumber());
//         user2.setAbout(user.getAbout());
//         user2.setProfilePic(user.getProfilePic());
//         user2.setEnabled(user.isEnabled());
//         user2.setEmailVerified(user.isEmailVerified());
//         user2.setPhoneVerified(user.isPhoneVerified());
//         user2.setProvider(user.getProvider());
//         user2.setProviderId(user.getProviderId());

//         User saved = userRepo.save(user2);
//         return Optional.of(saved);
//     }

//     @Override
//     public void deleteUser(String id) {
//         User user2 = userRepo.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("User not found with id "));
//         userRepo.delete(user2);
//     }

//     @Override
//     public boolean isUserExist(String userId) {
//         return userRepo.existsById(userId); // ✅ cleaner
//     }

//     @Override
//     public boolean isUserExistingByEmail(String email) {
//         return userRepo.existsByEmail(email); // ✅ cleaner
//     }

//     @Override
//     public List<User> getAllUsers() {
//         return userRepo.findAll();
//     }

//     @Override
//     public User getUserByEmail(String email) {

//         return userRepo.findByEmail(email).orElse(null);
//     }
// }


package com.smartcontacts.smartcontacts.controllers.services.Impl;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartcontacts.smartcontacts.controllers.repositories.UserRepo;
import com.smartcontacts.smartcontacts.controllers.services.UserService;
import com.smartcontacts.smartcontacts.entities.User;
import com.smartcontacts.smartcontacts.helpers.AppConstants;
import com.smartcontacts.smartcontacts.helpers.ResourceNotFoundException;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    // ✅ Constructor Injection (Best Practice)
    public UserServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ CREATE USER
    @Override
    public User saveUser(User user) {

        // Generate unique ID
        String userId = UUID.randomUUID().toString();
        user.setUserId(userId);

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Assign default role
        user.setRolesList(List.of(AppConstants.ROLE_USER));

        // Safe logging
        logger.info("Saving user with provider: {}", user.getProvider());

        return userRepo.save(user);
    }

    // ✅ GET USER BY ID
    @Override
    public User getUserById(String id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    // ✅ UPDATE USER
    @Override
    public User updateUser(User user) {

        User existingUser = userRepo.findById(user.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + user.getUserId()));

        // Update basic fields
        existingUser.setName(user.getName());

        // ✅ Email validation
        if (user.getEmail() != null && !user.getEmail().equals(existingUser.getEmail())) {
            if (userRepo.existsByEmail(user.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            existingUser.setEmail(user.getEmail());
        }

        // ✅ Update password only if provided
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        existingUser.setPhoneNumber(user.getPhoneNumber());
        existingUser.setAbout(user.getAbout());
        existingUser.setProfilePic(user.getProfilePic());

        // ❌ DO NOT update sensitive fields from frontend
        // existingUser.setRolesList(user.getRolesList());
        // existingUser.setEnabled(user.isEnabled());

        return userRepo.save(existingUser);
    }

    // ✅ DELETE USER
    @Override
    public void deleteUser(String id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        userRepo.delete(user);
    }

    // ✅ CHECK USER EXISTS BY ID
    @Override
    public boolean isUserExist(String userId) {
        return userRepo.existsById(userId);
    }

    // ✅ CHECK USER EXISTS BY EMAIL
    @Override
    public boolean isUserExistingByEmail(String email) {
        return userRepo.existsByEmail(email);
    }

    // ✅ GET ALL USERS
    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // ✅ GET USER BY EMAIL
    @Override
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }
}