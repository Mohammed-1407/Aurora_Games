package org.aurora.controller;

import org.aurora.model.Game;
import org.aurora.model.Genre;
import org.aurora.repository.GameRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for game-related operations.
 * 
 * Provides endpoints for browsing, searching, filtering, and sorting games
 * in the store catalog.
 */
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/games")
public class GameController {
    private final GameRepository repo;

    public GameController(GameRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Page<Game> list(
            @RequestParam(value = "q", required = false) String q,
            @RequestParam(value = "genre", required = false) Genre genre,
            @RequestParam(value = "minPrice", required = false) Double minPrice,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice,
            @RequestParam(value = "releasedAfter", required = false) String releasedAfter,
            @RequestParam(value = "releasedBefore", required = false) String releasedBefore,
            @RequestParam(value = "sort", required = false) String sortField,
            @RequestParam(value = "order", required = false) String order,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size
    ) {
        Sort sort;
        if (sortField != null && !sortField.isBlank()) {
            Sort.Direction dir = ("desc".equalsIgnoreCase(order)) ? Sort.Direction.DESC : Sort.Direction.ASC;
            if (sortField.equalsIgnoreCase("price")) sort = Sort.by(dir, "price");
            else if (sortField.equalsIgnoreCase("popularity") || sortField.equalsIgnoreCase("popularityScore")) sort = Sort.by(dir, "popularityScore");
            else if (sortField.equalsIgnoreCase("releaseDate")) sort = Sort.by(dir, "releaseDate");
            else {
                sort = Sort.unsorted();
            }
        } else {
            sort = Sort.unsorted();
        }
        Pageable pageable = PageRequest.of(page, size, sort);

        // Simple approach: fetch all and filter in-memory (fine for demo)
        List<Game> all = repo.findAll();
        List<Game> filtered = all.stream()
                .filter(g -> q == null || q.isBlank() || g.getTitle().toLowerCase().contains(q.toLowerCase()) || g.getDeveloper().toLowerCase().contains(q.toLowerCase()))
                .filter(g -> genre == null || g.getGenre() == genre)
                .filter(g -> minPrice == null || g.getPrice() >= minPrice)
                .filter(g -> maxPrice == null || g.getPrice() <= maxPrice)
                .filter(g -> {
                    if (releasedAfter == null || releasedAfter.isBlank()) return true;
                    LocalDate ra = LocalDate.parse(releasedAfter);
                    return g.getReleaseDate() != null && g.getReleaseDate().isAfter(ra);
                })
                .filter(g -> {
                    if (releasedBefore == null || releasedBefore.isBlank()) return true;
                    LocalDate rb = LocalDate.parse(releasedBefore);
                    return g.getReleaseDate() != null && g.getReleaseDate().isBefore(rb);
                })
                .collect(Collectors.toList());

        // Manual sorting if not handled by DB sort
        if (sort.isSorted()) {
            if (sort.getOrderFor("price") != null) {
                filtered = filtered.stream().sorted((a, b) -> {
                    int cmp = Double.compare(a.getPrice(), b.getPrice());
                    return sort.getOrderFor("price").isDescending() ? -cmp : cmp;
                }).collect(Collectors.toList());
            } else if (sort.getOrderFor("popularityScore") != null) {
                filtered = filtered.stream().sorted((a, b) -> {
                    int cmp = Integer.compare(a.getPopularityScore(), b.getPopularityScore());
                    return sort.getOrderFor("popularityScore").isDescending() ? -cmp : cmp;
                }).collect(Collectors.toList());
            } else if (sort.getOrderFor("releaseDate") != null) {
                filtered = filtered.stream().sorted((a, b) -> {
                    int cmp = a.getReleaseDate() == null || b.getReleaseDate() == null ? 0 : a.getReleaseDate().compareTo(b.getReleaseDate());
                    return sort.getOrderFor("releaseDate").isDescending() ? -cmp : cmp;
                }).collect(Collectors.toList());
            }
        }

        int from = Math.min(page * size, filtered.size());
        int to = Math.min(from + size, filtered.size());
        List<Game> pageContent = filtered.subList(from, to);
        return new PageImpl<>(pageContent, pageable, filtered.size());
    }
}