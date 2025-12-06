package org.aurora.service;

import org.aurora.model.Game;
import org.aurora.repository.GameRepository;
import org.springframework.stereotype.Service;

/**
 * Admin operations for managing catalog. For demo, it requires a Role check externally.
 */
@Service
public class AdminService {
    private final GameRepository gameRepo;

    public AdminService(GameRepository gameRepo) {
        this.gameRepo = gameRepo;
    }

    public void addGame(Game g) {
        gameRepo.save(g);
    }

    public void updateGame(Game updated) {
        Game existing = gameRepo.findById(updated.getId()).orElse(null);
        if (existing == null) return;
        existing.setTitle(updated.getTitle());
        existing.setDeveloper(updated.getDeveloper());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setGenre(updated.getGenre());
        existing.setReleaseDate(updated.getReleaseDate());
        existing.setCoverImageUrl(updated.getCoverImageUrl());
        existing.setPopularityScore(updated.getPopularityScore());
        gameRepo.save(existing);
    }

    public void deleteGame(String gameId) {
        gameRepo.deleteById(gameId);
    }
}

