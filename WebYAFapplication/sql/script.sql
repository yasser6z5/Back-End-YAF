-- 1. Drop and recreate database cleanly (MySQL 8)
DROP DATABASE IF EXISTS football_league_db;
CREATE DATABASE football_league_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

USE football_league_db;

-- 2. User Table (Sports Managers - Sign In / Sign Up integration)
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `zip` INT DEFAULT NULL,
  `phone` BIGINT DEFAULT NULL,
  `city` VARCHAR(255) DEFAULT NULL,
  `email` VARCHAR(255) DEFAULT NULL,
  `firstName` VARCHAR(255) DEFAULT NULL,
  `lastName` VARCHAR(255) DEFAULT NULL,
  `middleInitial` VARCHAR(255) DEFAULT NULL,
  `password` VARCHAR(255) DEFAULT NULL,
  `state` VARCHAR(255) DEFAULT NULL,
  `street` VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKemail` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 3. Teams Table (WP1)
CREATE TABLE `teams` (
  `team_id` INT NOT NULL AUTO_INCREMENT,
  `team_name` VARCHAR(100) NOT NULL,
  `city` VARCHAR(100) NOT NULL,
  `coach_name` VARCHAR(100) NOT NULL,
  `budget` INT NOT NULL DEFAULT 0,
  `manager_id` BIGINT NOT NULL,
  PRIMARY KEY (`team_id`),
  UNIQUE KEY `UK_team_name` (`team_name`),
  CONSTRAINT `chk_team_budget` CHECK (`budget` >= 0),
  CONSTRAINT `fk_team_manager` FOREIGN KEY (`manager_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 4. Players Table (WP2)
CREATE TABLE `players` (
  `player_id` INT NOT NULL AUTO_INCREMENT,
  `team_id` INT NOT NULL,
  `first_name` VARCHAR(50) NOT NULL,
  `last_name` VARCHAR(100) NOT NULL,
  `jersey_number` INT NOT NULL,
  `position` VARCHAR(50) NOT NULL,
  `birth_date` DATE NOT NULL,
  PRIMARY KEY (`player_id`),
  UNIQUE KEY `uq_team_jersey` (`team_id`, `jersey_number`),
  CONSTRAINT `chk_jersey_number` CHECK (`jersey_number` BETWEEN 1 AND 99),
  CONSTRAINT `fk_player_team` FOREIGN KEY (`team_id`) REFERENCES `teams` (`team_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 5. Matches Table (WP3)
CREATE TABLE `matches` (
  `match_id` INT NOT NULL AUTO_INCREMENT,
  `matchday` VARCHAR(50) NOT NULL,
  `match_date` DATETIME NOT NULL,
  `home_team_id` INT NOT NULL,
  `away_team_id` INT NOT NULL,
  `home_goals` INT NOT NULL DEFAULT 0,
  `away_goals` INT NOT NULL DEFAULT 0,
  PRIMARY KEY (`match_id`),
  CONSTRAINT `chk_goals_non_negative` CHECK (`home_goals` >= 0 AND `away_goals` >= 0),
  CONSTRAINT `fk_match_home_team` FOREIGN KEY (`home_team_id`) REFERENCES `teams` (`team_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_match_away_team` FOREIGN KEY (`away_team_id`) REFERENCES `teams` (`team_id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 6. Junction Table N:M (Starting and substitute players per match)
CREATE TABLE `match_players` (
  `match_id` INT NOT NULL,
  `player_id` INT NOT NULL,
  `is_starter` TINYINT NOT NULL DEFAULT 1,
  PRIMARY KEY (`match_id`, `player_id`),
  CONSTRAINT `fk_mp_match` FOREIGN KEY (`match_id`) REFERENCES `matches` (`match_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_mp_player` FOREIGN KEY (`player_id`) REFERENCES `players` (`player_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ==============================================================================
-- INITIAL SEED DATA
-- ==============================================================================

INSERT INTO `user` (`id`, `firstName`, `lastName`, `email`, `password`, `city`, `state`, `street`, `zip`, `phone`) VALUES 
(1, 'Florentino', 'Pérez', 'florentino@league.com', '1234', 'Madrid', 'Madrid', 'Av. Concha Espina 1', 28036, 600111222),
(2, 'Joan', 'Laporta', 'joan@league.com', '1234', 'Barcelona', 'Cataluña', 'C/ Arístides Maillol', 8028, 600333444);

INSERT INTO `teams` (`team_name`, `city`, `coach_name`, `budget`, `manager_id`) VALUES 
('Real Madrid CF', 'Madrid', 'Carlo Ancelotti', 500000000, 1),
('FC Barcelona', 'Barcelona', 'Hansi Flick', 400000000, 2);

INSERT INTO `players` (`team_id`, `first_name`, `last_name`, `jersey_number`, `position`, `birth_date`) VALUES 
(1, 'Thibaut', 'Courtois', 1, 'Goalkeeper', '1992-05-11'),
(1, 'Jude', 'Bellingham', 5, 'Midfielder', '2003-06-29'),
(1, 'Vinícius', 'Júnior', 7, 'Forward', '2000-07-12'),
(2, 'Marc-André', 'ter Stegen', 1, 'Goalkeeper', '1992-04-30'),
(2, 'Pedri', 'González', 8, 'Midfielder', '2002-11-25'),
(2, 'Lamine', 'Yamal', 19, 'Forward', '2007-07-13');

INSERT INTO `matches` (`matchday`, `match_date`, `home_team_id`, `away_team_id`, `home_goals`, `away_goals`) VALUES 
('Matchday 1', '2026-10-26 21:00:00', 1, 2, 2, 1);

INSERT INTO `match_players` (`match_id`, `player_id`, `is_starter`) VALUES 
(1, 1, 1),
(1, 2, 1),
(1, 3, 1),
(1, 4, 1),
(1, 5, 1),
(1, 6, 1);