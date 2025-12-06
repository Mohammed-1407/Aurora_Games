package org.aurora.model;

// CartItem.java
/**
 * Represents an item in the shopping cart.
 */
public class CartItem {
    private final String gameId;
    private final int quantity; // for games typically 1, but kept generic

    public CartItem(String gameId, int quantity) {
        this.gameId = gameId;
        this.quantity = Math.max(1, quantity);
    }

    public String getGameId() { return gameId; }
    public int getQuantity() { return quantity; }
}

