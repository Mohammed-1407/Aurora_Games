package org.aurora.service;

import org.aurora.model.Game;
import org.aurora.model.User;
import org.aurora.model.Order;
import org.aurora.model.Review;
import org.aurora.model.CartItem;
import org.aurora.model.ShoppingCart;
import org.aurora.repository.GameRepository;
import org.aurora.repository.UserRepository;
import org.aurora.repository.OrderRepository;
import org.aurora.repository.ReviewRepository;
import org.aurora.service.PaymentProcessor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * High level service for checkout and review handling.
 * 
 * This service handles the business logic for processing game purchases,
 * managing user libraries, and handling game reviews. It coordinates between
 * repositories and other services to complete complex operations.
 */
@Service
public class StoreService {
    private final GameRepository gameRepo;
    private final UserRepository userRepo;
    private final OrderRepository orderRepo;
    private final ReviewRepository reviewRepo;
    private final PaymentProcessor payment;

    public StoreService(GameRepository gameRepo, UserRepository userRepo,
                        OrderRepository orderRepo, ReviewRepository reviewRepo,
                        PaymentProcessor payment) {
        this.gameRepo = gameRepo;
        this.userRepo = userRepo;
        this.orderRepo = orderRepo;
        this.reviewRepo = reviewRepo;
        this.payment = payment;
    }

    /**
     * Checkout: charges, creates order, and adds games to user's library.
     * Returns created Order or null on failure.
     */
    @Transactional
    public Order checkout(ShoppingCart cart, String cardNumber, String cardHolder, String expiry, String cvv) {
        if (cart == null || cart.isEmpty()) {
            System.out.println("Cart is null or empty");
            return null;
        }
        
        // compute total
        double total = 0.0;
        List<String> gameIds = new ArrayList<>();
        for (CartItem item : cart.getItems()) {
            Game g = gameRepo.findById(item.getGameId()).orElse(null);
            if (g == null) {
                System.out.println("Game not found: " + item.getGameId());
                continue;
            }
            total += g.getPrice() * item.getQuantity();
            for (int i = 0; i < item.getQuantity(); i++) gameIds.add(g.getId());
        }
        
        System.out.println("Total amount: " + total);
        System.out.println("Game IDs for order: " + gameIds);
        
        boolean paid = payment.processCreditCard(cardNumber, cardHolder, expiry, cvv, total);
        if (!paid) {
            System.out.println("Payment processing failed");
            return null;
        }
        
        System.out.println("Payment successful");

        // grant games to user library
        User user = userRepo.findById(cart.getUserId()).orElse(null);
        if (user != null) {
            for (String gid : gameIds) user.addToLibrary(gid);
            user.clearCart(); // Clear cart in database
            userRepo.save(user);
            System.out.println("Games added to user library and cart cleared");
        } else {
            System.out.println("WARNING: User not found: " + cart.getUserId());
        }
        
        Order order = new Order(UUID.randomUUID().toString(), cart.getUserId(), gameIds, total);
        orderRepo.save(order);
        orderRepo.flush();
        System.out.println("Order saved: " + order.getOrderId() + " with " + order.getGameIds().size() + " games");
        
        cart.clear();
        return order;
    }

    /**
     * Adds a review and updates game's rating.
     */
    @Transactional
    public Review addReview(String userId, String gameId, String text, int stars) {
        User user = userRepo.findById(userId).orElse(null);
        Game game = gameRepo.findById(gameId).orElse(null);
        if (user == null || game == null) return null;
        Review r = new Review(UUID.randomUUID().toString(), userId, gameId, text, stars);
        reviewRepo.save(r);
        user.addReview(r);
        userRepo.save(user);
        game.addRating(stars);
        gameRepo.save(game);
        return r;
    }
}

