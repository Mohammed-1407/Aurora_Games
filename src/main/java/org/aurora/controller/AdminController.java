package org.aurora.controller;

import org.aurora.model.Game;
import org.aurora.model.Genre;
import org.aurora.service.AdminService;
import org.aurora.repository.GameRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/admin/games")
public class AdminController {
    private final AdminService adminService;
    private final GameRepository gameRepo;

    public AdminController(AdminService adminService, GameRepository gameRepo) {
        this.adminService = adminService;
        this.gameRepo = gameRepo;
    }

    @PostMapping
    public Map<String, Object> addGame(@RequestBody Map<String, Object> body) {
        String title = (String) body.get("title");
        String developer = (String) body.get("developer");
        String description = (String) body.get("description");
        double price = ((Number) body.get("price")).doubleValue();
        Genre genre = Genre.valueOf(((String) body.get("genre")).toUpperCase());
        LocalDate releaseDate = LocalDate.parse((String) body.get("releaseDate"));
        String coverImageUrl = (String) body.get("coverImageUrl");

        Game game = new Game(UUID.randomUUID().toString(), title, developer, description, price, genre, releaseDate, coverImageUrl);
        adminService.addGame(game);
        return Map.of("success", true, "gameId", game.getId());
    }

    @PutMapping("/{gameId}")
    public Map<String, Object> updateGame(@PathVariable String gameId, @RequestBody Map<String, Object> body) {
        Game existing = gameRepo.findById(gameId).orElse(null);
        if (existing == null) return Map.of("success", false, "message", "Game not found");

        if (body.containsKey("title")) existing.setTitle((String) body.get("title"));
        if (body.containsKey("developer")) existing.setDeveloper((String) body.get("developer"));
        if (body.containsKey("description")) existing.setDescription((String) body.get("description"));
        if (body.containsKey("price")) existing.setPrice(((Number) body.get("price")).doubleValue());
        if (body.containsKey("genre")) existing.setGenre(Genre.valueOf(((String) body.get("genre")).toUpperCase()));
        if (body.containsKey("releaseDate")) existing.setReleaseDate(LocalDate.parse((String) body.get("releaseDate")));
        if (body.containsKey("coverImageUrl")) existing.setCoverImageUrl((String) body.get("coverImageUrl"));

        adminService.updateGame(existing);
        return Map.of("success", true, "gameId", gameId);
    }

    @DeleteMapping("/{gameId}")
    public Map<String, Object> deleteGame(@PathVariable String gameId) {
        adminService.deleteGame(gameId);
        return Map.of("success", true, "message", "Game deleted");
    }
}
