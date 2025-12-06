package org.aurora.model;

// ShoppingCart.java
import java.util.ArrayList;
import java.util.List;

/**
 * Simple shopping cart that stores CartItem entries (gameId + qty).
 */
public class ShoppingCart {
    private final String userId;
    private final List<CartItem> items = new ArrayList<>();

    public ShoppingCart(String userId) {
        this.userId = userId;
    }

    public String getUserId() { return userId; }

    public void addItem(String gameId) {
        // for simplicity: do not merge duplicates; games are single-quantity
        items.add(new CartItem(gameId, 1));
    }

    public void removeItem(String gameId) {
        items.removeIf(ci -> ci.getGameId().equals(gameId));
    }

    public List<CartItem> getItems() { return new ArrayList<>(items); }

    public void clear() { items.clear(); }

    public boolean isEmpty() { return items.isEmpty(); }
}

