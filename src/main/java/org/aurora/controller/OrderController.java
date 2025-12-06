package org.aurora.controller;

import org.aurora.model.Game;
import org.aurora.model.Order;
import org.aurora.repository.GameRepository;
import org.aurora.repository.OrderRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository orderRepo;
    private final GameRepository gameRepo;

    public OrderController(OrderRepository orderRepo, GameRepository gameRepo) {
        this.orderRepo = orderRepo;
        this.gameRepo = gameRepo;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<Map<String, Object>> getOrders(@RequestParam(required = false) String userId) {
        System.out.println("=== GET ORDERS DEBUG ===");
        System.out.println("User ID filter: " + userId);
        
        List<Order> orders;
        if (userId != null && !userId.isEmpty()) {
            orders = orderRepo.findByUserId(userId);
        } else {
            orders = orderRepo.findAll();
        }
        
        System.out.println("Orders found: " + orders.size());
        
        // Enrich orders with game details
        return orders.stream().map(order -> {
            System.out.println("Processing order: " + order.getOrderId() + ", games: " + order.getGameIds().size());
            
            Map<String, Object> enrichedOrder = new HashMap<>();
            enrichedOrder.put("orderId", order.getOrderId());
            enrichedOrder.put("userId", order.getUserId());
            enrichedOrder.put("totalAmount", order.getTotalAmount());
            enrichedOrder.put("paymentMethod", order.getPaymentMethod());
            enrichedOrder.put("createdAt", order.getCreatedAt());
            
            // Force initialization and get full game objects
            List<String> gameIds = order.getGameIds();
            List<Game> games = gameIds.stream()
                .map(gameId -> {
                    Game game = gameRepo.findById(gameId).orElse(null);
                    if (game != null) {
                        System.out.println("  - Game found: " + game.getTitle());
                    } else {
                        System.out.println("  - Game NOT found: " + gameId);
                    }
                    return game;
                })
                .filter(game -> game != null)
                .collect(Collectors.toList());
            enrichedOrder.put("games", games);
            
            System.out.println("Enriched order with " + games.size() + " games");
            
            return enrichedOrder;
        }).collect(Collectors.toList());
    }

    @GetMapping("/{orderId}")
    @Transactional(readOnly = true)
    public Order getOrder(@PathVariable String orderId) {
        return orderRepo.findById(orderId).orElse(null);
    }
}
