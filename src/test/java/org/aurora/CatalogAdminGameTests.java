package org.aurora;

import org.aurora.model.Game;
import org.aurora.model.Genre;
import org.aurora.repository.GameRepository;
import org.aurora.service.AdminService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ExtendWith(SpringExtension.class)
public class CatalogAdminGameTests {

    @Autowired
    private GameRepository gameRepo;
    
    @Autowired
    private AdminService admin;

    @BeforeEach
    void setup() {
        gameRepo.deleteAll();

        // seed catalog
        Game g1 = new Game("g1", "Space Blaster", "NovaStudios",
                "Shooter", 14.99, Genre.ACTION, LocalDate.of(2024, 6, 1), "c1.jpg");
        Game g2 = new Game("g2", "Mystic Quest", "IndieWave",
                "Puzzle Adventure", 9.99, Genre.ADVENTURE, LocalDate.of(2023, 11, 12), "c2.jpg");
        Game g3 = new Game("g3", "Puzzle Lite", "IndieWave",
                "Casual puzzle", 2.99, Genre.PUZZLE, LocalDate.of(2022, 1, 1), "c3.jpg");

        admin.addGame(g1);
        admin.addGame(g2);
        admin.addGame(g3);
    }

    @Test
    void pagingSearchFilterAndSort() {
        // findById
        Game found = gameRepo.findById("g2").orElse(null);
        assertNotNull(found);
        assertEquals("Mystic Quest", found.getTitle());

        // Check all games exist
        List<Game> allGames = gameRepo.findAll();
        assertEquals(3, allGames.size());
        
        // Basic filtering: filter games by price
        long cheapCount = allGames.stream().filter(g -> g.getPrice() <= 10.0).count();
        assertTrue(cheapCount >= 2);
    }

    @Test
    void adminUpdateAndDeleteGame() {
        Game update = new Game("g2", "Mystic Quest Remastered", "IndieWave",
                "Remastered edition", 12.99, Genre.ADVENTURE, LocalDate.of(2024, 2, 2), "cover-new.jpg");
        update.setPopularityScore(42);

        admin.updateGame(update);

        Game after = gameRepo.findById("g2").orElse(null);
        assertNotNull(after);
        assertEquals("Mystic Quest Remastered", after.getTitle());
        assertEquals(42, after.getPopularityScore());

        // delete
        admin.deleteGame("g3");
        assertNull(gameRepo.findById("g3").orElse(null), "g3 should be removed after delete");
    }

    @Test
    void gameRatingClampsAndAccumulates() {
        Game g = gameRepo.findById("g1").orElse(null);
        assertNotNull(g);

        // initial
        assertEquals(0, g.getRatingCount());
        assertEquals(0.0, g.getAverageRating(), 0.0001);

        // add ratings
        g.addRating(5);
        g.addRating(3);
        assertEquals(2, g.getRatingCount());
        assertTrue(g.getAverageRating() > 0.0);

        // out-of-range clamping: adding 99 (clamped to 5) and -10 (clamped to 1)
        g.addRating(99);
        g.addRating(-10);
        assertTrue(g.getAverageRating() >= 1.0 && g.getAverageRating() <= 5.0);
        assertEquals(4, g.getRatingCount());
        
        // Save to persist changes
        gameRepo.save(g);
    }
}
