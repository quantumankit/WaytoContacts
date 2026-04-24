// package com.smartcontacts.smartcontacts.controllers.services;

// import java.util.List;
// import java.util.Optional;

// import com.smartcontacts.smartcontacts.entities.User;

// public interface UserService {

//     User saveUser(User user);

//     Optional<User> getUserById(String id);

//     Optional<User> updateUser(User user);

//     void deleteUser(String id);

//     boolean isUserExist(String userId);

//     boolean isUserExistingByEmail(String email);

//     List<User> getAllUsers();

//     User getUserByEmail(String email);

//     // Add more user-related methods as needed
// }


package com.smartcontacts.smartcontacts.controllers.services;

import java.util.List;
import java.util.Optional;

import com.smartcontacts.smartcontacts.entities.User;

public interface UserService {

    
    User saveUser(User user);

    
    Optional<User> getUserById(String id);
    Optional<User> getUserByEmail(String email);
    List<User> getAllUsers();

   
    User updateUser(User user);

    
    void deleteUser(String id);

    
    boolean existsById(String id);
    boolean existsByEmail(String email);
}