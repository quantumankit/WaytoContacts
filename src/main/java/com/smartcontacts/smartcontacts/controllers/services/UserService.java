package com.smartcontacts.smartcontacts.controllers.services;

import java.util.List;
import java.util.Optional;

import com.smartcontacts.smartcontacts.entities.User;

public interface UserService {

    User saveUser(User user);

    Optional<User> getUserById(String id);

    User getUserByEmail(String email);

    List<User> getAllUsers();

    Optional<User> updateUser(User user);

    void deleteUser(String id);

    boolean isUserExist(String userId);

    boolean isUserExistingByEmail(String email);
}