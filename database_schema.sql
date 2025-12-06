-- =====================================================
-- Aurora Games - Database Schema for MySQL Workbench
-- =====================================================
-- This script creates all tables for the Aurora Games store
-- Run this in MySQL Workbench to set up the database
-- =====================================================

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS `game_store` 
DEFAULT CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE `game_store`;

-- Drop existing tables if they exist (in reverse dependency order)
DROP TABLE IF EXISTS `game_screenshots`;
DROP TABLE IF EXISTS `order_items`;
DROP TABLE IF EXISTS `orders`;
DROP TABLE IF EXISTS `reviews`;
DROP TABLE IF EXISTS `user_wishlist`;
DROP TABLE IF EXISTS `user_library`;
DROP TABLE IF EXISTS `user_cart`;
DROP TABLE IF EXISTS `users`;
DROP TABLE IF EXISTS `games`;

-- =====================================================
-- GAMES TABLE
-- =====================================================
CREATE TABLE `games` (
  `id` VARCHAR(255) NOT NULL,
  `title` VARCHAR(500) NOT NULL,
  `developer` VARCHAR(255) DEFAULT NULL,
  `description` TEXT,
  `price` DOUBLE NOT NULL DEFAULT 0,
  `genre` VARCHAR(50) DEFAULT NULL,
  `release_date` DATE DEFAULT NULL,
  `cover_image_url` VARCHAR(1000) DEFAULT NULL,
  `popularity_score` INT DEFAULT 0,
  `average_rating` DOUBLE DEFAULT 0.0,
  `rating_count` INT DEFAULT 0,
  PRIMARY KEY (`id`),
  INDEX `idx_genre` (`genre`),
  INDEX `idx_price` (`price`),
  INDEX `idx_release_date` (`release_date`),
  INDEX `idx_popularity` (`popularity_score`),
  INDEX `idx_rating` (`average_rating`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- GAME_SCREENSHOTS TABLE
-- =====================================================
CREATE TABLE `game_screenshots` (
  `game_id` VARCHAR(255) NOT NULL,
  `screenshot_url` VARCHAR(1000) NOT NULL,
  INDEX `idx_game_id` (`game_id`),
  CONSTRAINT `fk_screenshot_game` 
    FOREIGN KEY (`game_id`) 
    REFERENCES `games` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- USERS TABLE
-- =====================================================
CREATE TABLE `users` (
  `id` VARCHAR(255) NOT NULL,
  `email` VARCHAR(255) NOT NULL UNIQUE,
  `password` VARCHAR(255) NOT NULL,
  `role` VARCHAR(50) NOT NULL DEFAULT 'USER',
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_email` (`email`),
  INDEX `idx_role` (`role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- USER_WISHLIST TABLE
-- =====================================================
CREATE TABLE `user_wishlist` (
  `user_id` VARCHAR(255) NOT NULL,
  `game_id` VARCHAR(255) NOT NULL,
  `added_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`, `game_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_game_id` (`game_id`),
  CONSTRAINT `fk_wishlist_user` 
    FOREIGN KEY (`user_id`) 
    REFERENCES `users` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
  CONSTRAINT `fk_wishlist_game` 
    FOREIGN KEY (`game_id`) 
    REFERENCES `games` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- USER_LIBRARY TABLE
-- =====================================================
CREATE TABLE `user_library` (
  `user_id` VARCHAR(255) NOT NULL,
  `game_id` VARCHAR(255) NOT NULL,
  `purchased_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`, `game_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_game_id` (`game_id`),
  CONSTRAINT `fk_library_user` 
    FOREIGN KEY (`user_id`) 
    REFERENCES `users` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
  CONSTRAINT `fk_library_game` 
    FOREIGN KEY (`game_id`) 
    REFERENCES `games` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- USER_CART TABLE
-- =====================================================
CREATE TABLE `user_cart` (
  `user_id` VARCHAR(255) NOT NULL,
  `game_id` VARCHAR(255) NOT NULL,
  `added_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_game_id` (`game_id`),
  CONSTRAINT `fk_cart_user` 
    FOREIGN KEY (`user_id`) 
    REFERENCES `users` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
  CONSTRAINT `fk_cart_game` 
    FOREIGN KEY (`game_id`) 
    REFERENCES `games` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- ORDERS TABLE
-- =====================================================
CREATE TABLE `orders` (
  `order_id` VARCHAR(255) NOT NULL,
  `user_id` VARCHAR(255) NOT NULL,
  `total_amount` DOUBLE NOT NULL DEFAULT 0,
  `payment_method` VARCHAR(100) DEFAULT NULL,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `status` VARCHAR(50) DEFAULT 'COMPLETED',
  PRIMARY KEY (`order_id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_created_at` (`created_at`),
  INDEX `idx_status` (`status`),
  CONSTRAINT `fk_order_user` 
    FOREIGN KEY (`user_id`) 
    REFERENCES `users` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- ORDER_ITEMS TABLE
-- =====================================================
CREATE TABLE `order_items` (
  `order_id` VARCHAR(255) NOT NULL,
  `game_id` VARCHAR(255) NOT NULL,
  INDEX `idx_order_id` (`order_id`),
  INDEX `idx_game_id` (`game_id`),
  CONSTRAINT `fk_order_item_order` 
    FOREIGN KEY (`order_id`) 
    REFERENCES `orders` (`order_id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
  CONSTRAINT `fk_order_item_game` 
    FOREIGN KEY (`game_id`) 
    REFERENCES `games` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- REVIEWS TABLE
-- =====================================================
CREATE TABLE `reviews` (
  `id` VARCHAR(255) NOT NULL,
  `user_id` VARCHAR(255) NOT NULL,
  `game_id` VARCHAR(255) NOT NULL,
  `text` TEXT,
  `stars` INT NOT NULL,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_user_id` (`user_id`),
  INDEX `idx_game_id` (`game_id`),
  INDEX `idx_stars` (`stars`),
  INDEX `idx_created_at` (`created_at`),
  CONSTRAINT `fk_review_user` 
    FOREIGN KEY (`user_id`) 
    REFERENCES `users` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
  CONSTRAINT `fk_review_game` 
    FOREIGN KEY (`game_id`) 
    REFERENCES `games` (`id`) 
    ON DELETE CASCADE 
    ON UPDATE CASCADE,
  CONSTRAINT `chk_stars_range` 
    CHECK (`stars` >= 1 AND `stars` <= 5)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- SAMPLE DATA (Optional - for testing)
-- =====================================================

-- Insert sample games
INSERT INTO `games` (`id`, `title`, `developer`, `description`, `price`, `genre`, `release_date`, `cover_image_url`, `popularity_score`, `average_rating`, `rating_count`) VALUES
('game001', 'The Witcher 3: Wild Hunt', 'CD Projekt Red', 'An epic open-world RPG adventure', 39.99, 'RPG', '2015-05-19', 'https://images.igdb.com/igdb/image/upload/t_cover_big/co1wyy.jpg', 95, 4.9, 1500),
('game002', 'Red Dead Redemption 2', 'Rockstar Games', 'Wild West action-adventure masterpiece', 59.99, 'ACTION', '2018-10-26', 'https://images.igdb.com/igdb/image/upload/t_cover_big/co1q1f.jpg', 90, 4.8, 1200),
('game003', 'Cyberpunk 2077', 'CD Projekt Red', 'Futuristic open-world RPG in Night City', 29.99, 'RPG', '2020-12-10', 'https://images.igdb.com/igdb/image/upload/t_cover_big/co2nv6.jpg', 85, 4.2, 800);

-- Insert sample user
INSERT INTO `users` (`id`, `email`, `password`, `role`) VALUES
('user001', 'admin@aurora.com', 'admin123', 'ADMIN'),
('user002', 'player@aurora.com', 'player123', 'USER');

-- Insert sample order
INSERT INTO `orders` (`order_id`, `user_id`, `total_amount`, `payment_method`, `status`) VALUES
('order001', 'user002', 69.98, 'Credit Card', 'COMPLETED');

-- Insert sample order items
INSERT INTO `order_items` (`order_id`, `game_id`) VALUES
('order001', 'game001'),
('order001', 'game002');

-- Insert sample review
INSERT INTO `reviews` (`id`, `user_id`, `game_id`, `text`, `stars`) VALUES
('review001', 'user002', 'game001', 'Absolutely amazing game! Best RPG I have ever played.', 5);

-- Insert sample wishlist
INSERT INTO `user_wishlist` (`user_id`, `game_id`) VALUES
('user002', 'game003');

-- Insert sample cart
INSERT INTO `user_cart` (`user_id`, `game_id`) VALUES
('user002', 'game001');

-- Insert sample library
INSERT INTO `user_library` (`user_id`, `game_id`) VALUES
('user002', 'game001'),
('user002', 'game002');

-- =====================================================
-- VIEWS (Optional - for reporting)
-- =====================================================

-- View: Game catalog with full details
CREATE OR REPLACE VIEW `v_game_catalog` AS
SELECT 
    g.id,
    g.title,
    g.developer,
    g.description,
    g.price,
    g.genre,
    g.release_date,
    g.cover_image_url,
    g.popularity_score,
    g.average_rating,
    g.rating_count,
    COUNT(DISTINCT r.id) as review_count,
    COUNT(DISTINCT ul.user_id) as owners_count
FROM games g
LEFT JOIN reviews r ON g.id = r.game_id
LEFT JOIN user_library ul ON g.id = ul.game_id
GROUP BY g.id, g.title, g.developer, g.description, g.price, 
         g.genre, g.release_date, g.cover_image_url, 
         g.popularity_score, g.average_rating, g.rating_count;

-- View: User purchase history
CREATE OR REPLACE VIEW `v_user_orders` AS
SELECT 
    o.order_id,
    o.user_id,
    u.email,
    o.total_amount,
    o.payment_method,
    o.created_at,
    o.status,
    COUNT(oi.game_id) as items_count
FROM orders o
JOIN users u ON o.user_id = u.id
LEFT JOIN order_items oi ON o.order_id = oi.order_id
GROUP BY o.order_id, o.user_id, u.email, o.total_amount, 
         o.payment_method, o.created_at, o.status;

-- =====================================================
-- STORED PROCEDURES (Optional)
-- =====================================================

DELIMITER $$

-- Procedure: Get top rated games
CREATE PROCEDURE `sp_get_top_rated_games`(IN limit_count INT)
BEGIN
    SELECT 
        id, title, developer, price, genre, 
        average_rating, rating_count, cover_image_url
    FROM games
    WHERE rating_count > 0
    ORDER BY average_rating DESC, rating_count DESC
    LIMIT limit_count;
END$$

-- Procedure: Get user statistics
CREATE PROCEDURE `sp_get_user_statistics`(IN user_uuid VARCHAR(255))
BEGIN
    SELECT 
        u.id,
        u.email,
        u.role,
        COUNT(DISTINCT ul.game_id) as library_count,
        COUNT(DISTINCT uw.game_id) as wishlist_count,
        COUNT(DISTINCT uc.game_id) as cart_count,
        COUNT(DISTINCT o.order_id) as order_count,
        COALESCE(SUM(o.total_amount), 0) as total_spent,
        COUNT(DISTINCT r.id) as review_count
    FROM users u
    LEFT JOIN user_library ul ON u.id = ul.user_id
    LEFT JOIN user_wishlist uw ON u.id = uw.user_id
    LEFT JOIN user_cart uc ON u.id = uc.user_id
    LEFT JOIN orders o ON u.id = o.user_id
    LEFT JOIN reviews r ON u.id = r.user_id
    WHERE u.id = user_uuid
    GROUP BY u.id, u.email, u.role;
END$$

-- Procedure: Add game to user library
CREATE PROCEDURE `sp_add_to_library`(
    IN user_uuid VARCHAR(255),
    IN game_uuid VARCHAR(255)
)
BEGIN
    INSERT INTO user_library (user_id, game_id)
    VALUES (user_uuid, game_uuid)
    ON DUPLICATE KEY UPDATE purchased_at = CURRENT_TIMESTAMP;
END$$

-- Procedure: Add game to cart
CREATE PROCEDURE `sp_add_to_cart`(
    IN user_uuid VARCHAR(255),
    IN game_uuid VARCHAR(255)
)
BEGIN
    INSERT INTO user_cart (user_id, game_id)
    VALUES (user_uuid, game_uuid)
    ON DUPLICATE KEY UPDATE added_at = CURRENT_TIMESTAMP;
END$$

-- Procedure: Clear user cart
CREATE PROCEDURE `sp_clear_cart`(IN user_uuid VARCHAR(255))
BEGIN
    DELETE FROM user_cart WHERE user_id = user_uuid;
END$$

DELIMITER ;

-- =====================================================
-- TRIGGERS (Optional - for data integrity)
-- =====================================================

DELIMITER $$

-- Trigger: Auto-add purchased games to user library
CREATE TRIGGER `tr_order_items_add_to_library`
AFTER INSERT ON `order_items`
FOR EACH ROW
BEGIN
    DECLARE user_uuid VARCHAR(255);
    
    -- Get user_id from the order
    SELECT user_id INTO user_uuid
    FROM orders
    WHERE order_id = NEW.order_id;
    
    -- Add game to user's library if not already there
    INSERT INTO user_library (user_id, game_id)
    VALUES (user_uuid, NEW.game_id)
    ON DUPLICATE KEY UPDATE purchased_at = CURRENT_TIMESTAMP;
END$$

-- Trigger: Update game rating when review is added
CREATE TRIGGER `tr_review_update_game_rating`
AFTER INSERT ON `reviews`
FOR EACH ROW
BEGIN
    UPDATE games
    SET 
        rating_count = rating_count + 1,
        average_rating = (
            SELECT AVG(stars)
            FROM reviews
            WHERE game_id = NEW.game_id
        )
    WHERE id = NEW.game_id;
END$$

DELIMITER ;

-- =====================================================
-- INDEXES FOR PERFORMANCE (Already included in table creation)
-- =====================================================

-- Additional composite indexes for common queries
CREATE INDEX `idx_games_genre_price` ON `games` (`genre`, `price`);
CREATE INDEX `idx_games_rating_popularity` ON `games` (`average_rating`, `popularity_score`);
CREATE INDEX `idx_reviews_game_created` ON `reviews` (`game_id`, `created_at`);
CREATE INDEX `idx_orders_user_created` ON `orders` (`user_id`, `created_at`);

-- =====================================================
-- GRANT PRIVILEGES (Adjust based on your user setup)
-- =====================================================

-- Grant privileges to the application user
-- GRANT SELECT, INSERT, UPDATE, DELETE ON game_store.* TO 'your_app_user'@'localhost';
-- FLUSH PRIVILEGES;

-- =====================================================
-- VERIFICATION QUERIES
-- =====================================================

-- Show all tables
SHOW TABLES;

-- Verify table structures
DESCRIBE games;
DESCRIBE users;
DESCRIBE orders;
DESCRIBE reviews;
DESCRIBE user_wishlist;
DESCRIBE user_library;
DESCRIBE user_cart;
DESCRIBE game_screenshots;
DESCRIBE order_items;

-- Check sample data
SELECT COUNT(*) as total_games FROM games;
SELECT COUNT(*) as total_users FROM users;
SELECT COUNT(*) as total_orders FROM orders;
SELECT COUNT(*) as total_reviews FROM reviews;
SELECT COUNT(*) as total_cart_items FROM user_cart;

-- =====================================================
-- END OF SCHEMA
-- =====================================================
