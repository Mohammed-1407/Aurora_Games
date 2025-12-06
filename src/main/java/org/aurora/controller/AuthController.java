package org.aurora.controller;

import org.aurora.model.User;
import org.aurora.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller for authentication-related operations.
 * 
 * Provides endpoints for user registration and login functionality.
 */
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        User user = authService.register(email, password);
        if (user == null) return Map.of("success", false, "message", "Email already exists");
        return Map.of("success", true, "userId", user.getId(), "email", user.getEmail());
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        User user = authService.login(email, password);
        if (user == null) return Map.of("success", false, "message", "Invalid credentials");
        return Map.of("success", true, "userId", user.getId(), "email", user.getEmail(), "role", user.getRole().toString());
    }
}