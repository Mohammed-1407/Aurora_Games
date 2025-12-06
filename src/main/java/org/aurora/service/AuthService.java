package org.aurora.service;

import org.aurora.model.User;
import org.aurora.model.Role;
import org.aurora.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

/**
 * Simple authentication and user registry service.
 * 
 * Handles user registration, login, and user lookup operations.
 * Works with UserRepository to persist user data.
 */
@Service
public class AuthService {
    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    /**
     * Registers a user. Returns user on success or null on duplicate email.
     */
    public User register(String email, String password) {
        if (userRepo.findByEmailIgnoreCase(email) != null) return null;
        User u = new User(UUID.randomUUID().toString(), email, password, Role.USER);
        return userRepo.save(u);
    }

    /**
     * Registers an admin (for demo).
     */
    public User registerAdmin(String email, String password) {
        if (userRepo.findByEmailIgnoreCase(email) != null) return null;
        User u = new User(UUID.randomUUID().toString(), email, password, Role.ADMIN);
        return userRepo.save(u);
    }

    /**
     * Basic login (email + password). Returns user or null.
     */
    public User login(String email, String password) {
        User user = userRepo.findByEmailIgnoreCase(email);
        if (user != null && user.checkPassword(password)) return user;
        return null;
    }

    public User findById(String id) {
        return userRepo.findById(id).orElse(null);
    }
}

