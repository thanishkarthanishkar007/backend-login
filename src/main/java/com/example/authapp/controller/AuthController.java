package com.example.authapp.controller;

import com.example.authapp.model.SignInRequest;
import com.example.authapp.model.SignUpRequest;
import com.example.authapp.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // POST /api/auth/signup
    @PostMapping("/signup")
    public ResponseEntity<Map<String, String>> signUp(@RequestBody SignUpRequest request) {

        // Basic validation
        if (request.getName() == null || request.getName().isEmpty()) {
            return ResponseEntity.badRequest().body(response("error", "Name is required."));
        }

        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            return ResponseEntity.badRequest().body(response("error", "Email is required."));
        }

        if (request.getPassword() == null || request.getPassword().length() < 6) {
            return ResponseEntity.badRequest().body(response("error", "Password must be at least 6 characters."));
        }

        String message = authService.signUp(request.getName(), request.getEmail(), request.getPassword());

        if (message.startsWith("Email is already")) {
            return ResponseEntity.badRequest().body(response("error", message));
        }

        return ResponseEntity.ok(response("message", message));
    }

    // POST /api/auth/signin
    @PostMapping("/signin")
    public ResponseEntity<Map<String, String>> signIn(@RequestBody SignInRequest request) {

        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            return ResponseEntity.badRequest().body(response("error", "Email is required."));
        }

        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            return ResponseEntity.badRequest().body(response("error", "Password is required."));
        }

        String message = authService.signIn(request.getEmail(), request.getPassword());

        if (message.startsWith("No account") || message.startsWith("Incorrect")) {
            return ResponseEntity.status(401).body(response("error", message));
        }

        return ResponseEntity.ok(response("message", message));
    }

    // Just a helper method to build response maps easily
    private Map<String, String> response(String key, String value) {
        Map<String, String> map = new HashMap<>();
        map.put(key, value);
        return map;
    }

}
