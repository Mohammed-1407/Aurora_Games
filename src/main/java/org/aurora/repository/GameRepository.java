package org.aurora.repository;

import org.aurora.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Game entities.
 * 
 * Provides CRUD operations for games and extends JpaRepository for
 * additional Spring Data JPA functionality.
 */
public interface GameRepository extends JpaRepository<Game, String> {
}
