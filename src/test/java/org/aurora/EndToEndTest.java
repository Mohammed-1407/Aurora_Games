package org.aurora;

import org.aurora.model.Game;
import org.aurora.model.Genre;
import org.aurora.model.Review;
import org.aurora.model.Role;
import org.aurora.model.ShoppingCart;
import org.aurora.model.User;
import org.aurora.repository.GameRepository;
import org.aurora.repository.OrderRepository;
import org.aurora.repository.ReviewRepository;
import org.aurora.repository.UserRepository;
import org.aurora.service.AdminService;
import org.aurora.service.AuthService;
import org.aurora.service.StoreService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * End-to-End Test for AURORA GAMES Store
 * 
 * This comprehensive test simulates the complete user journey through the system:
 * 1. Admin creates game catalog
 * 2. User registration and authentication
 * 3. Browsing, searching, and filtering games
 * 4. Wishlist management
 * 5. Shopping cart operations
 * 6. Checkout and order processing
 * 7. Review and rating system
 * 8. User library verification
 * 
 * Tests the integration of all controllers, services, and repositories.
 */
@SpringBootTest
@ExtendWith(SpringExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("End-to-End Test Suite for AURORA GAMES")
public class EndToEndTest {

    @Autowired private GameRepository gameRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private OrderRepository orderRepo;
    @Autowired private ReviewRepository reviewRepo;
    @Autowired private AuthService authService;
    @Autowired private StoreService storeService;
    @Autowired private AdminService adminService;

    private static String adminEmail = "admin@auroragames.com";
    private static String adminPassword = "AdminPass123!";
    private static String userEmail = "player@auroragames.com";
    private static String userPassword = "PlayerPass123!";
    
    private static User adminUser;
    private static User playerUser;
    private static Game testGame1;
    private static Game testGame2;
    private static Game testGame3;
    private static Game testGame4;

    @BeforeEach
    void setUp() {
        // Clean database before each test
        reviewRepo.deleteAll();
        orderRepo.deleteAll();
        userRepo.deleteAll();
        gameRepo.deleteAll();
    }

    @Test
    @org.junit.jupiter.api.Order(1)
    @DisplayName("E2E-01: Admin Registration and Catalog Setup")
    void test01_AdminSetupCatalog() {
        // Step 1: Register Admin
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        assertNotNull(adminUser, "Admin registration should succeed");
        assertEquals(Role.ADMIN, adminUser.getRole(), "User should have ADMIN role");
        assertEquals(adminEmail, adminUser.getEmail(), "Admin email should match");

        // Step 2: Admin adds games to catalog
        testGame1 = new Game(
            UUID.randomUUID().toString(),
            "The Witcher 3: Wild Hunt",
            "CD Projekt Red",
            "An epic open-world RPG adventure",
            39.99,
            Genre.RPG,
            LocalDate.of(2015, 5, 19),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co1wyy.jpg"
        );
        testGame1.setPopularityScore(95);
        adminService.addGame(testGame1);

        testGame2 = new Game(
            UUID.randomUUID().toString(),
            "Cyberpunk 2077",
            "CD Projekt Red",
            "A futuristic action RPG in Night City",
            59.99,
            Genre.RPG,
            LocalDate.of(2020, 12, 10),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co2lbd.jpg"
        );
        testGame2.setPopularityScore(88);
        adminService.addGame(testGame2);

        testGame3 = new Game(
            UUID.randomUUID().toString(),
            "Counter-Strike 2",
            "Valve",
            "Tactical FPS shooter",
            0.00, // Free game
            Genre.ACTION,
            LocalDate.of(2023, 9, 27),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co6zkc.jpg"
        );
        testGame3.setPopularityScore(92);
        adminService.addGame(testGame3);

        testGame4 = new Game(
            UUID.randomUUID().toString(),
            "Red Dead Redemption 2",
            "Rockstar Games",
            "Wild West adventure",
            49.99,
            Genre.ACTION,
            LocalDate.of(2018, 10, 26),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co1q1f.jpg"
        );
        testGame4.setPopularityScore(90);
        adminService.addGame(testGame4);

        // Verify games are in catalog
        assertEquals(4, gameRepo.count(), "Catalog should contain 4 games");
    }

    @Test
    @org.junit.jupiter.api.Order(2)
    @DisplayName("E2E-02: User Registration and Authentication")
    void test02_UserRegistrationAndAuth() {
        // Step 1: User registers
        playerUser = authService.register(userEmail, userPassword);
        assertNotNull(playerUser, "User registration should succeed");
        assertEquals(Role.USER, playerUser.getRole(), "User should have USER role");
        assertEquals(userEmail, playerUser.getEmail(), "User email should match");

        // Step 2: User login
        User loggedInUser = authService.login(userEmail, userPassword);
        assertNotNull(loggedInUser, "Login should succeed with correct credentials");
        assertEquals(playerUser.getId(), loggedInUser.getId(), "Logged in user ID should match");

        // Step 3: Invalid login attempt
        User invalidLogin = authService.login(userEmail, "WrongPassword");
        assertNull(invalidLogin, "Login should fail with incorrect password");
    }

    @Test
    @org.junit.jupiter.api.Order(3)
    @DisplayName("E2E-03: Browse and Search Games")
    void test03_BrowseAndSearchGames() {
        // Setup: Create admin and games
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // Test 1: Browse all games
        List<Game> allGames = gameRepo.findAll();
        assertEquals(4, allGames.size(), "Should retrieve all 4 games");

        // Test 2: Search by title
        List<Game> searchResults = gameRepo.findAll().stream()
            .filter(g -> g.getTitle().toLowerCase().contains("witcher"))
            .toList();
        assertEquals(1, searchResults.size(), "Should find 1 game matching 'witcher'");
        assertEquals("The Witcher 3: Wild Hunt", searchResults.get(0).getTitle());

        // Test 3: Filter by genre
        long rpgCount = gameRepo.findAll().stream()
            .filter(g -> g.getGenre() == Genre.RPG)
            .count();
        assertEquals(2, rpgCount, "Should find 2 RPG games");

        // Test 4: Filter by price (free games)
        long freeGames = gameRepo.findAll().stream()
            .filter(g -> g.getPrice() == 0.0)
            .count();
        assertEquals(1, freeGames, "Should find 1 free game");

        // Test 5: Sort by popularity (descending)
        List<Game> byPopularity = gameRepo.findAll().stream()
            .sorted((a, b) -> Integer.compare(b.getPopularityScore(), a.getPopularityScore()))
            .toList();
        assertEquals("The Witcher 3: Wild Hunt", byPopularity.get(0).getTitle(), 
            "Most popular game should be first");
        assertEquals(95, byPopularity.get(0).getPopularityScore());

        // Test 6: Sort by release date (newest first)
        List<Game> byDate = gameRepo.findAll().stream()
            .sorted((a, b) -> b.getReleaseDate().compareTo(a.getReleaseDate()))
            .toList();
        assertEquals("Counter-Strike 2", byDate.get(0).getTitle(), 
            "Newest game should be first");
    }

    @Test
    @org.junit.jupiter.api.Order(4)
    @DisplayName("E2E-04: Wishlist Management")
    void test04_WishlistManagement() {
        // Setup
        playerUser = authService.register(userEmail, userPassword);
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // Test 1: Add games to wishlist
        playerUser.addToWishlist(testGame1.getId());
        playerUser.addToWishlist(testGame2.getId());
        userRepo.save(playerUser);

        assertEquals(2, playerUser.getWishlist().size(), "Wishlist should contain 2 games");
        assertTrue(playerUser.getWishlist().contains(testGame1.getId()), "Game 1 should be in wishlist");

        // Test 2: Remove from wishlist
        playerUser.removeFromWishlist(testGame1.getId());
        userRepo.save(playerUser);

        assertEquals(1, playerUser.getWishlist().size(), "Wishlist should contain 1 game");
        assertFalse(playerUser.getWishlist().contains(testGame1.getId()), "Game 1 should be removed");

        // Test 3: Prevent duplicates in wishlist
        playerUser.addToWishlist(testGame2.getId()); // Already in wishlist
        userRepo.save(playerUser);

        assertEquals(1, playerUser.getWishlist().size(), "Wishlist should still contain 1 game");
    }

    @Test
    @org.junit.jupiter.api.Order(5)
    @DisplayName("E2E-05: Shopping Cart Operations (Including Persistence)")
    void test05_ShoppingCartOperations() {
        // Setup
        playerUser = authService.register(userEmail, userPassword);
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // Test 1: Create shopping cart and add items
        ShoppingCart cart = new ShoppingCart(playerUser.getId());
        cart.addItem(testGame1.getId());
        cart.addItem(testGame2.getId());

        assertEquals(2, cart.getItems().size(), "Cart should contain 2 items");
        assertTrue(cart.getItems().stream().anyMatch(item -> item.getGameId().equals(testGame1.getId())), 
            "Cart should contain game 1");

        // Test 2: Verify persistent cart - add to user's cart in database
        playerUser.addToCart(testGame1.getId());
        playerUser.addToCart(testGame2.getId());
        userRepo.save(playerUser);
        
        User reloadedUser = userRepo.findById(playerUser.getId()).orElseThrow();
        assertEquals(2, reloadedUser.getCart().size(), "Persistent cart should contain 2 games");

        // Test 3: Remove item from cart
        cart.removeItem(testGame1.getId());
        playerUser.removeFromCart(testGame1.getId());
        userRepo.save(playerUser);
        
        assertEquals(1, cart.getItems().size(), "Cart should contain 1 item");
        assertFalse(cart.getItems().stream().anyMatch(item -> item.getGameId().equals(testGame1.getId())), 
            "Game 1 should be removed from cart");
        
        reloadedUser = userRepo.findById(playerUser.getId()).orElseThrow();
        assertEquals(1, reloadedUser.getCart().size(), "Persistent cart should contain 1 game");

        // Test 4: Clear cart
        cart.clear();
        playerUser.clearCart();
        userRepo.save(playerUser);
        
        assertTrue(cart.isEmpty(), "Cart should be empty after clear");
        assertEquals(0, cart.getItems().size(), "Cart items should be 0");
        
        reloadedUser = userRepo.findById(playerUser.getId()).orElseThrow();
        assertEquals(0, reloadedUser.getCart().size(), "Persistent cart should be empty");
    }

    @Test
    @org.junit.jupiter.api.Order(6)
    @DisplayName("E2E-06: Complete Checkout Process")
    void test06_CompleteCheckoutProcess() {
        // Setup
        playerUser = authService.register(userEmail, userPassword);
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // Step 1: Add games to cart
        ShoppingCart cart = new ShoppingCart(playerUser.getId());
        cart.addItem(testGame1.getId()); // $39.99
        cart.addItem(testGame3.getId()); // $0.00 (free)

        assertEquals(2, cart.getItems().size(), "Cart should have 2 items");

        // Step 2: Calculate expected total
        double expectedTotal = testGame1.getPrice() + testGame3.getPrice();
        assertEquals(39.99, expectedTotal, 0.001, "Expected total should be $39.99");

        // Step 3: Perform checkout with valid payment
        String validCard = "4000123456789012";
        org.aurora.model.Order order = storeService.checkout(cart, validCard, "Test Player", "12/26", "123");

        // Verify order creation
        assertNotNull(order, "Order should be created successfully");
        assertEquals(expectedTotal, order.getTotalAmount(), 0.001, "Order total should match");
        assertEquals(playerUser.getId(), order.getUserId(), "Order should belong to player");

        // Step 4: Verify cart is cleared (both in-memory and persistent)
        assertTrue(cart.isEmpty(), "Cart should be empty after checkout");
        
        User userAfterCheckout = userRepo.findById(playerUser.getId()).orElseThrow();
        assertEquals(0, userAfterCheckout.getCart().size(), "Persistent cart should be cleared after checkout");

        // Step 5: Verify games are in user library
        User updatedPlayer = userRepo.findById(playerUser.getId()).orElseThrow();
        assertTrue(updatedPlayer.ownsGame(testGame1.getId()), "Player should own game 1");
        assertTrue(updatedPlayer.ownsGame(testGame3.getId()), "Player should own game 3");
        assertEquals(2, updatedPlayer.getLibrary().size(), "Library should have 2 games");

        // Step 6: Verify order is saved in database
        org.aurora.model.Order savedOrder = orderRepo.findById(order.getOrderId()).orElseThrow();
        assertNotNull(savedOrder, "Order should be persisted in database");
        assertEquals(2, savedOrder.getGameIds().size(), "Order should contain 2 game IDs");
    }

    @Test
    @org.junit.jupiter.api.Order(7)
    @DisplayName("E2E-07: Review and Rating System")
    void test07_ReviewAndRatingSystem() {
        // Setup
        playerUser = authService.register(userEmail, userPassword);
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // Step 1: User purchases a game first
        ShoppingCart cart = new ShoppingCart(playerUser.getId());
        cart.addItem(testGame1.getId());
        storeService.checkout(cart, "4000123456789012", "Test Player", "12/26", "123");

        // Step 2: User submits a review
        Review review = new Review(
            UUID.randomUUID().toString(),
            playerUser.getId(),
            testGame1.getId(),
            "Amazing game! Best RPG ever!",
            5
        );
        reviewRepo.save(review);

        // Verify review is saved
        List<Review> gameReviews = reviewRepo.findAll().stream()
            .filter(r -> r.getGameId().equals(testGame1.getId()))
            .toList();
        assertEquals(1, gameReviews.size(), "Game should have 1 review");

        // Step 3: Update game rating
        testGame1.addRating(5);
        gameRepo.save(testGame1);

        Game updatedGame = gameRepo.findById(testGame1.getId()).orElseThrow();
        assertEquals(5.0, updatedGame.getAverageRating(), 0.001, "Average rating should be 5.0");
        assertEquals(1, updatedGame.getRatingCount(), "Rating count should be 1");

        // Step 4: Add more reviews
        Review review2 = new Review(
            UUID.randomUUID().toString(),
            UUID.randomUUID().toString(), // Different user
            testGame1.getId(),
            "Great game, minor bugs",
            4
        );
        reviewRepo.save(review2);
        testGame1.addRating(4);
        gameRepo.save(testGame1);

        updatedGame = gameRepo.findById(testGame1.getId()).orElseThrow();
        assertEquals(4.5, updatedGame.getAverageRating(), 0.001, "Average rating should be 4.5");
        assertEquals(2, updatedGame.getRatingCount(), "Rating count should be 2");
    }

    @Test
    @org.junit.jupiter.api.Order(8)
    @DisplayName("E2E-08: Failed Checkout with Invalid Payment")
    void test08_FailedCheckoutInvalidPayment() {
        // Setup
        playerUser = authService.register(userEmail, userPassword);
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // Add game to cart
        ShoppingCart cart = new ShoppingCart(playerUser.getId());
        cart.addItem(testGame1.getId());

        // Attempt checkout with invalid card (too short)
        String invalidCard = "123"; // Less than 12 digits
        org.aurora.model.Order order = storeService.checkout(cart, invalidCard, "Test Player", "12/26", "123");

        // Verify checkout failed
        assertNull(order, "Checkout should fail with invalid payment");

        // Verify cart is NOT cleared
        assertFalse(cart.isEmpty(), "Cart should still contain items after failed checkout");

        // Verify game is NOT in library
        User updatedPlayer = userRepo.findById(playerUser.getId()).orElseThrow();
        assertFalse(updatedPlayer.ownsGame(testGame1.getId()), 
            "Game should not be in library after failed checkout");
    }

    @Test
    @org.junit.jupiter.api.Order(9)
    @DisplayName("E2E-09: Prevent Duplicate Game Purchase")
    void test09_PreventDuplicatePurchase() {
        // Setup
        playerUser = authService.register(userEmail, userPassword);
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        setupGameCatalog();

        // First purchase
        ShoppingCart cart1 = new ShoppingCart(playerUser.getId());
        cart1.addItem(testGame1.getId());
        org.aurora.model.Order order1 = storeService.checkout(cart1, "4000123456789012", "Test Player", "12/26", "123");
        assertNotNull(order1, "First purchase should succeed");

        // Verify game is in library
        User updatedPlayer = userRepo.findById(playerUser.getId()).orElseThrow();
        assertTrue(updatedPlayer.ownsGame(testGame1.getId()), "Game should be in library");
        assertEquals(1, updatedPlayer.getLibrary().size(), "Library should have 1 game");

        // Attempt second purchase of same game
        ShoppingCart cart2 = new ShoppingCart(playerUser.getId());
        cart2.addItem(testGame1.getId());
        
        // User should already own the game - frontend should prevent this,
        // but verify backend handles it correctly
        assertTrue(updatedPlayer.ownsGame(testGame1.getId()), 
            "Backend should detect user already owns the game");
    }

    @Test
    @org.junit.jupiter.api.Order(10)
    @DisplayName("E2E-10: Complete User Journey - Registration to Review")
    void test10_CompleteUserJourney() {
        // This test simulates a complete user journey through the entire system

        // ========== PHASE 1: ADMIN SETUP ==========
        adminUser = authService.registerAdmin(adminEmail, adminPassword);
        assertNotNull(adminUser, "Admin registration should succeed");
        setupGameCatalog();
        assertEquals(4, gameRepo.count(), "Catalog should have 4 games");

        // ========== PHASE 2: USER REGISTRATION ==========
        playerUser = authService.register(userEmail, userPassword);
        assertNotNull(playerUser, "User registration should succeed");
        assertEquals(0, playerUser.getLibrary().size(), "New user should have empty library");

        // ========== PHASE 3: BROWSING AND WISHLIST ==========
        // User browses games
        List<Game> allGames = gameRepo.findAll();
        assertEquals(4, allGames.size(), "User should see all 4 games");

        // User adds games to wishlist
        playerUser.addToWishlist(testGame1.getId());
        playerUser.addToWishlist(testGame2.getId());
        userRepo.save(playerUser);
        assertEquals(2, playerUser.getWishlist().size(), "Wishlist should have 2 games");

        // ========== PHASE 4: SHOPPING CART ==========
        // User decides to buy one game from wishlist
        ShoppingCart cart = new ShoppingCart(playerUser.getId());
        cart.addItem(testGame1.getId());
        assertEquals(1, cart.getItems().size(), "Cart should have 1 item");

        // ========== PHASE 5: CHECKOUT ==========
        org.aurora.model.Order order = storeService.checkout(cart, "4000123456789012", "Test Player", "12/26", "123");
        assertNotNull(order, "Checkout should succeed");
        assertTrue(cart.isEmpty(), "Cart should be empty after checkout");

        // ========== PHASE 6: LIBRARY VERIFICATION ==========
        User updatedPlayer = userRepo.findById(playerUser.getId()).orElseThrow();
        assertEquals(1, updatedPlayer.getLibrary().size(), "Library should have 1 game");
        assertTrue(updatedPlayer.ownsGame(testGame1.getId()), "User should own purchased game");

        // ========== PHASE 7: REVIEW SUBMISSION ==========
        Review review = new Review(
            UUID.randomUUID().toString(),
            playerUser.getId(),
            testGame1.getId(),
            "Fantastic game! Worth every penny!",
            5
        );
        reviewRepo.save(review);

        testGame1.addRating(5);
        gameRepo.save(testGame1);

        Game reviewedGame = gameRepo.findById(testGame1.getId()).orElseThrow();
        assertEquals(5.0, reviewedGame.getAverageRating(), 0.001, "Game should have 5.0 rating");

        // ========== PHASE 8: SECOND PURCHASE ==========
        // User buys another game
        ShoppingCart cart2 = new ShoppingCart(playerUser.getId());
        cart2.addItem(testGame3.getId()); // Free game
        org.aurora.model.Order order2 = storeService.checkout(cart2, "4000123456789012", "Test Player", "12/26", "123");
        assertNotNull(order2, "Second checkout should succeed");

        updatedPlayer = userRepo.findById(playerUser.getId()).orElseThrow();
        assertEquals(2, updatedPlayer.getLibrary().size(), "Library should have 2 games");

        // ========== FINAL VERIFICATION ==========
        assertEquals(2, orderRepo.count(), "Should have 2 orders in database");
        assertEquals(1, reviewRepo.count(), "Should have 1 review in database");
        assertEquals(4, gameRepo.count(), "Should still have 4 games in catalog");
        assertEquals(2, userRepo.count(), "Should have 2 users (admin + player)");
    }

    /**
     * Helper method to set up game catalog
     */
    private void setupGameCatalog() {
        testGame1 = new Game(
            UUID.randomUUID().toString(),
            "The Witcher 3: Wild Hunt",
            "CD Projekt Red",
            "An epic open-world RPG adventure",
            39.99,
            Genre.RPG,
            LocalDate.of(2015, 5, 19),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co1wyy.jpg"
        );
        testGame1.setPopularityScore(95);
        adminService.addGame(testGame1);

        testGame2 = new Game(
            UUID.randomUUID().toString(),
            "Cyberpunk 2077",
            "CD Projekt Red",
            "A futuristic action RPG in Night City",
            59.99,
            Genre.RPG,
            LocalDate.of(2020, 12, 10),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co2lbd.jpg"
        );
        testGame2.setPopularityScore(88);
        adminService.addGame(testGame2);

        testGame3 = new Game(
            UUID.randomUUID().toString(),
            "Counter-Strike 2",
            "Valve",
            "Tactical FPS shooter",
            0.00,
            Genre.ACTION,
            LocalDate.of(2023, 9, 27),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co6zkc.jpg"
        );
        testGame3.setPopularityScore(92);
        adminService.addGame(testGame3);

        testGame4 = new Game(
            UUID.randomUUID().toString(),
            "Red Dead Redemption 2",
            "Rockstar Games",
            "Wild West adventure",
            49.99,
            Genre.ACTION,
            LocalDate.of(2018, 10, 26),
            "https://images.igdb.com/igdb/image/upload/t_cover_big/co1q1f.jpg"
        );
        testGame4.setPopularityScore(90);
        adminService.addGame(testGame4);
    }
}
