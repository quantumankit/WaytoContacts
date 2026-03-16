package com.smartcontacts.smartcontacts.controllers.services;

import java.util.List;
import java.util.Optional;

import com.smartcontacts.smartcontacts.entities.User;

public interface UserService {

    User saveUser(User user);

    Optional<User> getUserById(String id);

    Optional<User> updatUser(User user);

    void deleteUser(String id);

    boolean isUserExist(String userId);

    boolean isUserExistingByEmail(String email);

    List<User> getAllUsers();

    // Add more user-related methods as needed
}
