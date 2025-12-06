package org.aurora;

import org.aurora.model.User;
import org.aurora.model.Role;
import org.aurora.model.Review;
import org.aurora.model.CartItem;
import org.aurora.service.AuthService;
import org.aurora.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ExtendWith(SpringExtension.class)
public class AuthAndUserTests {

    @Autowired
    private AuthService auth;
    
    @Autowired
    private UserRepository userRepo;

    @BeforeEach
    void setup() {
        userRepo.deleteAll();
    }

    @Test
    void registerLoginAndDuplicateEmail() {
        // Successful registration
        User u = auth.register("alice@example.com", "pw");
        assertNotNull(u);
        assertEquals(Role.USER, u.getRole());

        // Admin registration
        User admin = auth.registerAdmin("admin@example.com", "apw");
        assertNotNull(admin);
        assertEquals(Role.ADMIN, admin.getRole());

        // Duplicate email -> null
        User dup = auth.register("alice@example.com", "other");
        assertNull(dup, "register should return null for duplicate email");

        // Login success
        User logged = auth.login("alice@example.com", "pw");
        assertNotNull(logged);
        assertEquals(u.getId(), logged.getId());

        // Wrong password -> null
        User wrong = auth.login("alice@example.com", "badpw");
        assertNull(wrong);
    }

    @Test
    void wishlistLibraryAndReviewsBehavior() {
        User u = auth.register("bob@example.com", "secret");
        assertNotNull(u);

        // Wishlist add/remove
        u.addToWishlist("g100");
        assertTrue(u.getWishlist().contains("g100"));
        u.removeFromWishlist("g100");
        assertFalse(u.getWishlist().contains("g100"));

        // Library add / ownsGame
        u.addToLibrary("g200");
        assertTrue(u.ownsGame("g200"));
        assertTrue(u.getLibrary().contains("g200"));

        // Reviews container
        Review rev = new Review(UUID.randomUUID().toString(), u.getId(), "g200", "Nice!", 4);
        u.addReview(rev);
        assertTrue(u.getReviews().stream().anyMatch(r -> r.getId().equals(rev.getId())));
    }

    @Test
    void cartItemQuantityClampsAtLeastOne() {
        CartItem itemZero = new CartItem("g1", 0);
        assertEquals(1, itemZero.getQuantity(), "CartItem should clamp quantity to at least 1");

        CartItem itemNegative = new CartItem("g2", -5);
        assertEquals(1, itemNegative.getQuantity(), "Negative quantity should be clamped to 1");

        CartItem itemPositive = new CartItem("g3", 3);
        assertEquals(3, itemPositive.getQuantity());
    }

    @Test
    void loginWithNullEmailThrows() {
        // Implementation uses equalsIgnoreCase on stored email; passing null will cause NPE
        assertThrows(NullPointerException.class, () -> auth.login(null, "pw"),
                "login should throw NullPointerException when email is null (demonstrates exception path)");
    }
}
