package com.example.auth;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // In-memory store for demo purposes
    private final Map<String, String> users = new HashMap<>();

    // Register a user
    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        if (users.containsKey(username)) {
            throw new RuntimeException("User already exists!");
        }

        users.put(username, password);
        return Map.of("message", "User registered successfully");
    }

    // Login a user
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        if (!users.containsKey(username) || !users.get(username).equals(password)) {
            throw new RuntimeException("Invalid username or password");
        }

        // Return a dummy token for now
        return Map.of("token", UUID.randomUUID().toString());
    }
}
