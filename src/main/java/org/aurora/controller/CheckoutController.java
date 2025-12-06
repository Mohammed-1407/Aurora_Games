package org.aurora.controller;

import org.aurora.model.Order;
import org.aurora.model.ShoppingCart;
import org.aurora.repository.OrderRepository;
import org.aurora.service.StoreService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/checkout")
public class CheckoutController {
    private final StoreService storeService;
    private final OrderRepository orderRepo;

    public CheckoutController(StoreService storeService, OrderRepository orderRepo) {
        this.storeService = storeService;
        this.orderRepo = orderRepo;
    }

    @PostMapping
    @Transactional
    public Map<String, Object> checkout(@RequestBody Map<String, Object> body) {
        String userId = (String) body.get("userId");
        String paymentMethod = (String) body.get("paymentMethod");
        String cardNumber = (String) body.get("cardNumber");
        String cardHolder = (String) body.get("cardHolder");
        String expiry = (String) body.get("expiry");
        String cvv = (String) body.get("cvv");
        
        System.out.println("=== CHECKOUT DEBUG ===");
        System.out.println("User ID: " + userId);
        System.out.println("Payment Method: " + paymentMethod);
        
        // Build cart from gameIds
        ShoppingCart cart = new ShoppingCart(userId);
        if (body.containsKey("gameIds")) {
            for (Object gid : (Iterable<?>) body.get("gameIds")) {
                cart.addItem((String) gid);
            }
        }
        
        System.out.println("Cart items: " + cart.getItems().size());

        // Use dummy card details if not provided (simplified payment flow)
        if (cardNumber == null) cardNumber = "4111111111111111";
        if (cardHolder == null) cardHolder = "Test User";
        if (expiry == null) expiry = "12/25";
        if (cvv == null) cvv = "123";

        Order order = storeService.checkout(cart, cardNumber, cardHolder, expiry, cvv);
        if (order == null) {
            System.out.println("Order creation failed!");
            return Map.of("success", false, "message", "Payment failed");
        }
        
        System.out.println("Order created: " + order.getOrderId());
        System.out.println("Order game IDs: " + order.getGameIds());
        
        // Set payment method and save again
        if (paymentMethod != null) {
            order.setPaymentMethod(paymentMethod);
            orderRepo.save(order);
            orderRepo.flush();
            System.out.println("Payment method set and saved: " + paymentMethod);
        }
        
        // Verify the order was saved
        Order savedOrder = orderRepo.findById(order.getOrderId()).orElse(null);
        if (savedOrder != null) {
            System.out.println("Order verified in DB: " + savedOrder.getOrderId());
            System.out.println("Saved order game count: " + savedOrder.getGameIds().size());
        } else {
            System.out.println("WARNING: Order not found in DB after save!");
        }
        
        return Map.of("success", true, "orderId", order.getOrderId(), "total", order.getTotalAmount());
    }
}
