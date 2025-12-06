package org.aurora.model;

// Review.java
import java.time.LocalDateTime;
import jakarta.persistence.*;

/**
 * Represents a review left by a user for a game.
 */
@Entity
@Table(name = "reviews")
public class Review {
    @Id
    private String id;
    private String userId;
    private String gameId;
    private String text;
    private int stars; // 1..5
    private LocalDateTime createdAt;

    public Review() {}

    public Review(String id, String userId, String gameId, String text, int stars) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.text = text;
        this.stars = Math.max(1, Math.min(5, stars));
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getGameId() { return gameId; }
    public String getText() { return text; }
    public int getStars() { return stars; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return String.format("%d★ by %s — %s", stars, userId, text);
    }
}

