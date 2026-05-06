// package com.smartcontacts.smartcontacts.controllers.repositories;

// import java.util.Optional;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.smartcontacts.smartcontacts.entities.User;

// @Repository
// public interface UserRepo extends JpaRepository<User, String> {

//     Optional<User> findByEmail(String email);

//     Optional<User> findByEmailAndPassword(String eamil, String password);

//     boolean existsByEmail(String email);
// }

package com.smartcontacts.smartcontacts.controllers.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartcontacts.smartcontacts.entities.User;

@Repository
public interface UserRepo extends JpaRepository<User, String> {

    Optional<User> findByEmail(String email);

    Optional<User> findByEmailAndPassword(String eamil, String password);

    boolean existsByEmail(String email);
}