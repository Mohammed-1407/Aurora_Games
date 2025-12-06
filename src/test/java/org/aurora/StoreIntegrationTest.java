package org.aurora;

import org.aurora.model.Game;
import org.aurora.model.Genre;
import org.aurora.model.Order;
import org.aurora.model.Review;
import org.aurora.model.User;
import org.aurora.model.CartItem;
import org.aurora.model.ShoppingCart;
import org.aurora.repository.GameRepository;
import org.aurora.repository.UserRepository;
import org.aurora.repository.OrderRepository;
import org.aurora.repository.ReviewRepository;
import org.aurora.service.AuthService;
import org.aurora.service.StoreService;
import org.aurora.service.AdminService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Test for the Game Store system.
 * This test verifies the correct interaction between multiple services (AuthService,
 * AdminService, GameRepository, ShoppingCart, StoreService, User).
 */
@SpringBootTest
@ExtendWith(SpringExtension.class)
public class StoreIntegrationTest {

    @Autowired
    private GameRepository gameRepo;
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private OrderRepository orderRepo;
    
    @Autowired
    private ReviewRepository reviewRepo;
    
    @Autowired
    private AuthService auth;
    
    @Autowired
    private StoreService store;
    
    @Autowired
    private AdminService admin;

    /**
     * Setup method to clean database before each test run.
     */
    @BeforeEach
    void setUp() {
        // Clean up test data
        reviewRepo.deleteAll();
        orderRepo.deleteAll();
        userRepo.deleteAll();
        gameRepo.deleteAll();
    }

    @Test
    @DisplayName("IT-01: Successful checkout updates user library and clears cart")
    void successfulCheckout_ShouldUpdateLibraryAndClearCart() {
        // 1. Setup: Register Admin and User
        User adminUser = auth.registerAdmin("admin@test.com", "secure");
        User player = auth.register("player@test.com", "password123");
        assertNotNull(player, "User registration failed.");

        // 2. Admin Action: Add a Game to the Catalog
        Game newGame = new Game(UUID.randomUUID().toString(), "Integration Test Game", "Test Devs",
                "A game to test integration.", 49.99, Genre.RPG, LocalDate.now(), "url");
        admin.addGame(newGame);
        assertNotNull(gameRepo.findById(newGame.getId()).orElse(null), "Game should be in catalog.");

        // 3. User Action: Add the Game to the Shopping Cart
        ShoppingCart cart = new ShoppingCart(player.getId());
        cart.addItem(newGame.getId());
        assertEquals(1, cart.getItems().size(), "Cart should contain one item.");

        // 4. Store Action: Perform Checkout
        // The PaymentProcessor's demo logic requires a card number length >= 12
        String validCard = "4000123456789012";
        Order order = store.checkout(cart, validCard, "Tester Name", "12/26", "007");

        // 5. Assertions: Verify Checkout Outcome

        // A. The order must be successful
        assertNotNull(order, "Checkout process failed, expected successful order.");

        // B. The game must be in the user's library (refresh user from DB)
        User updatedPlayer = userRepo.findById(player.getId()).orElse(null);
        assertNotNull(updatedPlayer, "User should exist in database.");
        assertTrue(updatedPlayer.ownsGame(newGame.getId()), "User library should contain the purchased game.");
        assertEquals(1, updatedPlayer.getLibrary().size(), "Library size should be 1.");

        // C. The shopping cart must be cleared
        assertTrue(cart.isEmpty(), "Shopping cart should be empty after successful checkout.");

        // D. Verify order details
        assertEquals(newGame.getPrice(), order.getTotalAmount(), 0.001, "Order total should match game price.");
        assertEquals(player.getId(), order.getUserId(), "Order should be linked to the correct user.");
    }
}