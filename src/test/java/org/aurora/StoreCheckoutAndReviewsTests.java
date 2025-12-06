package org.aurora;

import org.aurora.model.*;
import org.aurora.repository.GameRepository;
import org.aurora.repository.UserRepository;
import org.aurora.repository.OrderRepository;
import org.aurora.repository.ReviewRepository;
import org.aurora.service.AuthService;
import org.aurora.service.StoreService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ExtendWith(SpringExtension.class)
public class StoreCheckoutAndReviewsTests {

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

    @BeforeEach
    void setup() {
        // Clean up
        reviewRepo.deleteAll();
        orderRepo.deleteAll();
        userRepo.deleteAll();
        gameRepo.deleteAll();

        // create user and game
        auth.register("buyer@example.com", "pw");
        Game g = new Game("buy1", "Buy Me", "Dev", "Nice", 5.00, Genre.INDIE, LocalDate.now(), "img.jpg");
        gameRepo.save(g);
    }

    @Test
    void checkoutSuccessClearsCartAndCreatesOrder() {
        User buyer = auth.login("buyer@example.com", "pw");
        assertNotNull(buyer);

        ShoppingCart cart = new ShoppingCart(buyer.getId());
        cart.addItem("buy1");

        // process with valid card length (>= 12)
        Order order = store.checkout(cart, "411111111111", "Buyer", "12/30", "123");
        assertNotNull(order, "Order should be created after successful payment");
        assertEquals(buyer.getId(), order.getUserId());
        assertTrue(order.getGameIds().contains("buy1"));
        assertTrue(order.getTotalAmount() >= 5.0);
        assertTrue(cart.isEmpty(), "Cart should be cleared after successful checkout");
        
        // Refresh user from DB
        User updatedBuyer = userRepo.findById(buyer.getId()).orElse(null);
        assertNotNull(updatedBuyer);
        assertTrue(updatedBuyer.ownsGame("buy1"));
    }

    @Test
    void checkoutFailureLeavesCartAndReturnsNull() {
        User buyer = auth.login("buyer@example.com", "pw");
        assertNotNull(buyer);

        ShoppingCart cart = new ShoppingCart(buyer.getId());
        cart.addItem("buy1");

        // invalid card -> process fails
        Order failed = store.checkout(cart, "123", "x", "x", "x");
        assertNull(failed, "Checkout should return null on payment failure");
        assertFalse(cart.isEmpty(), "Cart should remain intact when payment fails");
    }

    @Test
    void addReviewValidAndInvalidCases() {
        User buyer = auth.login("buyer@example.com", "pw");
        assertNotNull(buyer);

        // add review after (or before) purchase - implementation allows either
        Review r = store.addReview(buyer.getId(), "buy1", "Loved it", 5);
        assertNotNull(r);
        assertEquals(5, r.getStars());
        
        // Refresh game from DB
        Game game = gameRepo.findById("buy1").orElse(null);
        assertNotNull(game);
        assertTrue(game.getRatingCount() >= 1);

        // invalid user
        Review badUser = store.addReview("no-user", "buy1", "x", 4);
        assertNull(badUser);

        // invalid game
        Review badGame = store.addReview(buyer.getId(), "no-game", "x", 4);
        assertNull(badGame);
    }
}
