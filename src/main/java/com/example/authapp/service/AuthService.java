package com.example.authapp.service;

import com.example.authapp.model.User;
import com.example.authapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // Using BCrypt to hash passwords
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String signUp(String name, String email, String password) {

        // Check if someone already signed up with this email
        if (userRepository.existsByEmail(email)) {
            return "Email is already registered. Please use a different email.";
        }

        // Hash the password before saving
        String hashedPassword = passwordEncoder.encode(password);

        // Create a new user and save to MongoDB
        User newUser = new User(name, email, hashedPassword);
        userRepository.save(newUser);

        return "Sign up successful! Welcome, " + name + ".";
    }

    public String signIn(String email, String password) {

        // Try to find the user by email
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            return "No account found with this email.";
        }

        User user = userOptional.get();

        // Check if the entered password matches the stored hashed password
        boolean passwordMatches = passwordEncoder.matches(password, user.getPassword());

        if (!passwordMatches) {
            return "Incorrect password. Please try again.";
        }

        return "Sign in successful! Welcome back, " + user.getName() + ".";
    }

}
