package org.aurora.controller;

import org.aurora.model.Review;
import org.aurora.model.User;
import org.aurora.repository.UserRepository;
import org.aurora.service.StoreService;
import org.aurora.repository.ReviewRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/reviews")
public class ReviewController {
    private final StoreService storeService;
    private final ReviewRepository reviewRepo;
    private final UserRepository userRepo;

    public ReviewController(StoreService storeService, ReviewRepository reviewRepo, UserRepository userRepo) {
        this.storeService = storeService;
        this.reviewRepo = reviewRepo;
        this.userRepo = userRepo;
    }

    @PostMapping
    public Map<String, Object> addReview(@RequestBody Map<String, Object> body) {
        String userId = (String) body.get("userId");
        String gameId = (String) body.get("gameId");
        String text = (String) body.get("text");
        int stars = ((Number) body.get("stars")).intValue();
        
        Review review = storeService.addReview(userId, gameId, text, stars);
        if (review == null) return Map.of("success", false, "message", "Failed to add review");
        return Map.of("success", true, "reviewId", review.getId());
    }

    @GetMapping
    public List<Map<String, Object>> getReviews(@RequestParam(required = false) String gameId) {
        List<Review> reviews;
        if (gameId != null && !gameId.isEmpty()) {
            reviews = reviewRepo.findAll().stream()
                .filter(r -> r.getGameId().equals(gameId))
                .collect(Collectors.toList());
        } else {
            reviews = reviewRepo.findAll();
        }
        
        // Enrich reviews with user email
        return reviews.stream().map(review -> {
            Map<String, Object> enrichedReview = new HashMap<>();
            enrichedReview.put("id", review.getId());
            enrichedReview.put("userId", review.getUserId());
            enrichedReview.put("gameId", review.getGameId());
            enrichedReview.put("text", review.getText());
            enrichedReview.put("stars", review.getStars());
            enrichedReview.put("createdAt", review.getCreatedAt());
            
            // Get user email
            User user = userRepo.findById(review.getUserId()).orElse(null);
            enrichedReview.put("userEmail", user != null ? user.getEmail() : "Unknown User");
            
            return enrichedReview;
        }).collect(Collectors.toList());
    }
}
