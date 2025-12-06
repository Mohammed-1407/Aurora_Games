package org.aurora.model;

// Order.java
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;

/**
 * Represents a completed order (purchase).
 */
@Entity
@Table(name = "orders")
public class Order {
    @Id
    private String orderId;
    private String userId;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "order_items", joinColumns = @JoinColumn(name = "order_id"))
    @Column(name = "game_id")
    private List<String> gameIds;
    
    private double totalAmount;
    private String paymentMethod;
    private LocalDateTime createdAt;

    public Order() {}

    public Order(String orderId, String userId, List<String> gameIds, double totalAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.gameIds = gameIds;
        this.totalAmount = totalAmount;
        this.createdAt = LocalDateTime.now();
    }

    public String getOrderId() { return orderId; }
    public String getUserId() { return userId; }
    public List<String> getGameIds() { return gameIds; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return String.format("Order %s for %s: $%.2f (%d items)", orderId, userId, totalAmount, gameIds.size());
    }
}

