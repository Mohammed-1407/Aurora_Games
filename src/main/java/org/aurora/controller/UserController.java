package org.aurora.controller;

import org.aurora.model.Game;
import org.aurora.model.User;
import org.aurora.repository.GameRepository;
import org.aurora.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepo;
    private final GameRepository gameRepo;

    public UserController(UserRepository userRepo, GameRepository gameRepo) {
        this.userRepo = userRepo;
        this.gameRepo = gameRepo;
    }

    // Get user by ID (for session validation)
    @GetMapping("/{userId}")
    public User getUserById(@PathVariable String userId) {
        return userRepo.findById(userId).orElse(null);
    }

    @GetMapping("/{userId}/wishlist")
    @Transactional(readOnly = true)
    public List<Game> getWishlist(@PathVariable String userId) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return List.of();
        
        // Force initialization of wishlist collection
        List<String> wishlistIds = user.getWishlist();
        
        // Return full game objects instead of just IDs
        return wishlistIds.stream()
            .map(gameId -> gameRepo.findById(gameId).orElse(null))
            .filter(game -> game != null)
            .collect(Collectors.toList());
    }

    @PostMapping("/{userId}/wishlist")
    @Transactional
    public Map<String, Object> addToWishlist(@PathVariable String userId, @RequestBody Map<String, String> body) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return Map.of("success", false, "message", "User not found");
        
        String gameId = body.get("gameId");
        if (gameId == null || gameId.trim().isEmpty()) {
            return Map.of("success", false, "message", "Invalid game ID");
        }
        
        user.addToWishlist(gameId);
        userRepo.save(user);
        userRepo.flush(); // Force immediate database update
        
        return Map.of("success", true, "wishlist", user.getWishlist());
    }

    @DeleteMapping("/{userId}/wishlist/{gameId}")
    @Transactional
    public Map<String, Object> removeFromWishlist(@PathVariable String userId, @PathVariable String gameId) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return Map.of("success", false, "message", "User not found");
        
        user.removeFromWishlist(gameId);
        userRepo.save(user);
        userRepo.flush();
        
        return Map.of("success", true, "wishlist", user.getWishlist());
    }

    @GetMapping("/{userId}/library")
    @Transactional(readOnly = true)
    public List<String> getLibrary(@PathVariable String userId) {
        User user = userRepo.findById(userId).orElse(null);
        return user != null ? user.getLibrary() : List.of();
    }

    // Shopping Cart endpoints
    @GetMapping("/{userId}/cart")
    @Transactional(readOnly = true)
    public List<Game> getCart(@PathVariable String userId) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return List.of();
        
        // Return full game objects
        return user.getCart().stream()
            .map(gameId -> gameRepo.findById(gameId).orElse(null))
            .filter(game -> game != null)
            .collect(Collectors.toList());
    }

    @PostMapping("/{userId}/cart")
    @Transactional
    public Map<String, Object> addToCart(@PathVariable String userId, @RequestBody Map<String, String> body) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return Map.of("success", false, "message", "User not found");
        
        String gameId = body.get("gameId");
        if (gameId == null || gameId.trim().isEmpty()) {
            return Map.of("success", false, "message", "Invalid game ID");
        }
        
        user.addToCart(gameId);
        userRepo.save(user);
        userRepo.flush();
        
        return Map.of("success", true, "cart", user.getCart());
    }

    @DeleteMapping("/{userId}/cart/{gameId}")
    @Transactional
    public Map<String, Object> removeFromCart(@PathVariable String userId, @PathVariable String gameId) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return Map.of("success", false, "message", "User not found");
        
        user.removeFromCart(gameId);
        userRepo.save(user);
        userRepo.flush();
        
        return Map.of("success", true, "cart", user.getCart());
    }

    @DeleteMapping("/{userId}/cart")
    @Transactional
    public Map<String, Object> clearCart(@PathVariable String userId) {
        User user = userRepo.findById(userId).orElse(null);
        if (user == null) return Map.of("success", false, "message", "User not found");
        
        user.clearCart();
        userRepo.save(user);
        userRepo.flush();
        
        return Map.of("success", true, "cart", List.of());
    }
}
