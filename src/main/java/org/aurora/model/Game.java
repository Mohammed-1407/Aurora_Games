package org.aurora.model;

// Game.java
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

/**
 * Represents a game in the store.
 * 
 * This entity maps to the 'games' table in the database and contains all
 * information about a game including title, developer, price, genre,
 * release date, ratings, cover image, and screenshots.
 */
@Entity
@Table(name = "games")
public class Game {
    @Id
    private String id;              // unique id (string for simplicity)
    private String title;
    private String developer;
    private String description;
    private double price;
    @Enumerated(EnumType.STRING)
    private Genre genre;
    private LocalDate releaseDate;
    private String coverImageUrl;         // just a URL or path string
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "game_screenshots", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "screenshot_url")
    private List<String> screenshotUrls = new ArrayList<>();
    
    private int popularityScore;          // simple popularity metric (higher = more popular)
    private double averageRating;         // 0.0 - 5.0
    private int ratingCount;

    public Game() {}

    public Game(String id, String title, String developer, String description,
                double price, Genre genre, LocalDate releaseDate, String coverImageUrl) {
        this.id = id;
        this.title = title;
        this.developer = developer;
        this.description = description;
        this.price = price;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.coverImageUrl = coverImageUrl;
        this.screenshotUrls = new ArrayList<>();
        this.popularityScore = 0;
        this.averageRating = 0.0;
        this.ratingCount = 0;
    }

    // --- Getters & setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDeveloper() { return developer; }
    public void setDeveloper(String developer) { this.developer = developer; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    public String getCoverImageUrl() { return coverImageUrl; }
    public void setCoverImageUrl(String coverImageUrl) { this.coverImageUrl = coverImageUrl; }
    public List<String> getScreenshotUrls() { 
        if (screenshotUrls == null) screenshotUrls = new ArrayList<>();
        return screenshotUrls; 
    }
    public void setScreenshotUrls(List<String> screenshotUrls) { this.screenshotUrls = screenshotUrls; }
    public void addScreenshot(String url) {
        if (screenshotUrls == null) screenshotUrls = new ArrayList<>();
        screenshotUrls.add(url);
    }
    public int getPopularityScore() { return popularityScore; }
    public void setPopularityScore(int popularityScore) { this.popularityScore = popularityScore; }
    public double getAverageRating() { return averageRating; }
    public int getRatingCount() { return ratingCount; }

    /**
     * Adds a new rating and updates average rating.
     * @param stars rating 1..5
     */
    public void addRating(int stars) {
        if (stars < 1) stars = 1;
        if (stars > 5) stars = 5;
        double total = this.averageRating * this.ratingCount;
        total += stars;
        this.ratingCount++;
        this.averageRating = total / this.ratingCount;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - $%.2f - %.2f★ - Genre: %s", title, developer, price, averageRating, genre);
    }
}

