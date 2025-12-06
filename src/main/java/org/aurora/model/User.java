package org.aurora.model;

// User.java
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

/**
 * Represents a user account.
 * 
 * This entity maps to the 'users' table in the database and contains user
 * information including email, password (stored as plain text for demo),
 * role, wishlist, library, and reviews.
 * 
 * Note: password is stored as plain text for the demo; do NOT do this in production.
 */
@Entity
@Table(name = "users")
public class User {
    @Id
    private String id;
    private String email;
    private String password; // demo only; in prod store a salted hash
    @Enumerated(EnumType.STRING)
    private Role role;

    // Collections representing user data
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_wishlist", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "game_id")
    private List<String> wishlistGameIds = new ArrayList<>();
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_library", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "game_id")
    private List<String> libraryGameIds = new ArrayList<>();
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_cart", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "game_id")
    private List<String> cartGameIds = new ArrayList<>();
    
    @Transient
    private List<Review> reviews = new ArrayList<>();

    public User() {}

    public User(String id, String email, String password, Role role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Role getRole() { return role; }

    /**
     * Validates credentials (demo).
     */
    public boolean checkPassword(String attempt) {
        return password != null && password.equals(attempt);
    }

    // Wishlist
    public void addToWishlist(String gameId) {
        if (wishlistGameIds == null) {
            wishlistGameIds = new ArrayList<>();
        }
        if (gameId != null && !wishlistGameIds.contains(gameId)) {
            wishlistGameIds.add(gameId);
        }
    }
    public void removeFromWishlist(String gameId) { 
        if (wishlistGameIds != null) {
            wishlistGameIds.remove(gameId);
        }
    }
    public List<String> getWishlist() { 
        if (wishlistGameIds == null) {
            wishlistGameIds = new ArrayList<>();
        }
        return new ArrayList<>(wishlistGameIds); 
    }

    // Library
    public void addToLibrary(String gameId) {
        if (libraryGameIds == null) {
            libraryGameIds = new ArrayList<>();
        }
        if (gameId != null && !libraryGameIds.contains(gameId)) {
            libraryGameIds.add(gameId);
        }
    }
    public boolean ownsGame(String gameId) { 
        if (libraryGameIds == null) {
            return false;
        }
        return libraryGameIds.contains(gameId); 
    }
    public List<String> getLibrary() { 
        if (libraryGameIds == null) {
            libraryGameIds = new ArrayList<>();
        }
        return new ArrayList<>(libraryGameIds); 
    }

    // Reviews
    public void addReview(Review r) { reviews.add(r); }
    public List<Review> getReviews() { return new ArrayList<>(reviews); }

    // Cart
    public void addToCart(String gameId) {
        if (cartGameIds == null) {
            cartGameIds = new ArrayList<>();
        }
        if (gameId != null && !cartGameIds.contains(gameId)) {
            cartGameIds.add(gameId);
        }
    }
    public void removeFromCart(String gameId) { 
        if (cartGameIds != null) {
            cartGameIds.remove(gameId);
        }
    }
    public void clearCart() {
        if (cartGameIds != null) {
            cartGameIds.clear();
        }
    }
    public List<String> getCart() { 
        if (cartGameIds == null) {
            cartGameIds = new ArrayList<>();
        }
        return new ArrayList<>(cartGameIds); 
    }

    @Override
    public String toString() {
        return String.format("User[%s, %s, role=%s]", id, email, role);
    }
}

