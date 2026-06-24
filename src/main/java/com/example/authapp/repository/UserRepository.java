package com.example.authapp.repository;

import com.example.authapp.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    // Find a user by their email address
    Optional<User> findByEmail(String email);

    // Check if email already exists
    boolean existsByEmail(String email);

}
