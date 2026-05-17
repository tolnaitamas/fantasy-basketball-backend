CREATE DATABASE fbl_db;

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    role VARCHAR(20) DEFAULT 'user' NOT NULL,
    password_hash TEXT NOT NULL
);

CREATE TABLE nba_players (
    player_id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    primary_position VARCHAR(5) NOT NULL, 
    player_url VARCHAR(255) UNIQUE,        
    draft_value DECIMAL(10, 2) DEFAULT 0.00
);

CREATE TABLE leagues (
    league_id SERIAL PRIMARY KEY,
    league_name VARCHAR(50) UNIQUE NOT NULL,
    invite_code VARCHAR(5) UNIQUE NOT NULL,
    max_teams INTEGER DEFAULT 10,
    scoring_type VARCHAR(50) NOT NULL, 
    draft_type VARCHAR(50) NOT NULL,   
    creator_id INTEGER UNIQUE REFERENCES users(user_id) ON DELETE CASCADE 
);

CREATE TABLE teams (
    team_id SERIAL PRIMARY KEY,
    league_id INTEGER REFERENCES leagues(league_id) ON DELETE CASCADE,
    owner_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    team_name VARCHAR(50) NOT NULL,
    budget DECIMAL(10, 2) DEFAULT 0.00, 
    wins INTEGER DEFAULT 0,
    losses INTEGER DEFAULT 0,
    weekly_fantasy_points DECIMAL(10, 2) DEFAULT 0.0,
    total_fantasy_points DECIMAL(10, 2) DEFAULT 0.0, 
    UNIQUE(league_id, owner_id) 
);

CREATE TABLE rosters (
    roster_id SERIAL PRIMARY KEY,
    team_id INTEGER REFERENCES teams(team_id) ON DELETE CASCADE,
    player_id INTEGER REFERENCES nba_players(player_id) ON DELETE CASCADE,
    roster_position VARCHAR(10) NOT NULL, 
    UNIQUE(team_id, player_id) 
);

CREATE TABLE player_daily_stats (
    stat_id SERIAL PRIMARY KEY,
    player_id INTEGER REFERENCES nba_players(player_id) ON DELETE CASCADE,
    game_date DATE NOT NULL,
    pts INTEGER DEFAULT 0,
    fg3m INTEGER DEFAULT 0,
    fga INTEGER DEFAULT 0,
    fgm INTEGER DEFAULT 0,
    fta INTEGER DEFAULT 0,
    ftm INTEGER DEFAULT 0,
    reb INTEGER DEFAULT 0,
    ast INTEGER DEFAULT 0,
    stl INTEGER DEFAULT 0,
    blk INTEGER DEFAULT 0,
    tov INTEGER DEFAULT 0,
    fantasy_points DECIMAL(10, 2) DEFAULT 0.00,
    UNIQUE(player_id, game_date)
);

CREATE TABLE matchups (
    matchup_id SERIAL PRIMARY KEY,
    league_id INTEGER REFERENCES leagues(league_id) ON DELETE CASCADE,
    week_number INTEGER NOT NULL,
    team1_id INTEGER REFERENCES teams(team_id) ON DELETE CASCADE,
    team2_id INTEGER REFERENCES teams(team_id) ON DELETE CASCADE,
    team1_score DECIMAL(10, 2) DEFAULT 0.0,
    team2_score DECIMAL(10, 2) DEFAULT 0.0,
    winner_team_id INTEGER REFERENCES teams(team_id)
);

CREATE TABLE league_messages (
    message_id SERIAL PRIMARY KEY,
    league_id INTEGER REFERENCES leagues(league_id) ON DELETE CASCADE,
    author_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE draft_picks (
    pick_id SERIAL PRIMARY KEY,
    league_id INTEGER REFERENCES leagues(league_id) ON DELETE CASCADE,
    team_id INTEGER REFERENCES teams(team_id) ON DELETE CASCADE,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    pick_number INTEGER NOT NULL,
    player_id INTEGER REFERENCES nba_players(player_id) ON DELETE SET NULL,
    UNIQUE(league_id, pick_number)
);


INSERT INTO users (username, role, password_hash) VALUES
('admin_master',  'admin', '$2a$10$OGDCAvKgvOgDVYtryQ9p6eTfRgrVjYH5xTcmpxYtWFDoC4BCnbole'),
('jancsika_99',   'user',  '$2a$10$OGDCAvKgvOgDVYtryQ9p6eTfRgrVjYH5xTcmpxYtWFDoC4BCnbole'),
('hoops_fan',     'user',  '$2a$10$OGDCAvKgvOgDVYtryQ9p6eTfRgrVjYH5xTcmpxYtWFDoC4BCnbole'),
('kobe_forever',  'user',  '$2a$10$OGDCAvKgvOgDVYtryQ9p6eTfRgrVjYH5xTcmpxYtWFDoC4BCnbole'),
('splash_bro',    'user',  '$2a$10$OGDCAvKgvOgDVYtryQ9p6eTfRgrVjYH5xTcmpxYtWFDoC4BCnbole'),
('dunk_king',     'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('fantasy_guru',  'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('baller_01',     'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('buzzer_beater', 'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('triple_double', 'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('swish_master',  'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('crossover_kid', 'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe'),
('pick_and_roll', 'user',  '$2a$10$yOZb/S6j8jV0RzI9vN0g0.6l/T40Wc3/27E/1R5Rz7N/l8wE5sEWe');

INSERT INTO nba_players (name, primary_position, player_url, draft_value) VALUES
('Luka Dončić', 'PG', 'd/doncilu01', 65.00), ('Shai Gilgeous-Alexander', 'PG', 'g/gilgesh01', 60.00),
('Giannis Antetokounmpo', 'PF', 'a/antetgi01', 58.00), ('Jayson Tatum', 'SF', 't/tatumja01', 55.00),
('Anthony Edwards', 'SG', 'e/edwaran01', 50.00), ('Jalen Brunson', 'PG', 'b/brunsja01', 48.00),
('Kevin Durant', 'PF', 'd/duranke01', 52.00), ('Devin Booker', 'SG', 'b/bookede01', 49.00),
('Donovan Mitchell', 'SG', 'm/mitchdo01', 48.00), ('Tyrese Maxey', 'PG', 'm/maxeyty01', 45.00),
('Stephen Curry', 'PG', 'c/curryst01', 46.00), ('De''Aaron Fox', 'PG', 'f/foxde01', 44.00),
('Trae Young', 'PG', 'y/youngtr01', 42.00), ('LeBron James', 'SF', 'j/jamesle01', 45.00),
('Nikola Jokić', 'C', 'j/jokicni01', 70.00), ('Jaylen Brown', 'SG', 'b/brownja02', 40.00),
('Damian Lillard', 'PG', 'l/lillada01', 42.00), ('Tyrese Haliburton', 'PG', 'h/halibty01', 44.00),
('Anthony Davis', 'PF', 'd/davisan02', 55.00), ('DeMar DeRozan', 'SF', 'd/derozde01', 35.00),
('Julius Randle', 'PF', 'r/randlju01', 35.00), ('Lauri Markkanen', 'PF', 'm/markkla01', 38.00),
('Zion Williamson', 'PF', 'w/willizi01', 38.00), ('Kyrie Irving', 'PG', 'i/irvinky01', 40.00),
('Paul George', 'SF', 'g/georgpa01', 38.00), ('Paolo Banchero', 'PF', 'b/banchpa01', 40.00),
('Karl-Anthony Towns', 'C', 't/townska01', 36.00), ('Kawhi Leonard', 'SF', 'l/leonaka01', 38.00),
('Jimmy Butler', 'SF', 'b/butleji01', 37.00), ('Desmond Bane', 'SG', 'b/banede01', 35.00),
('Mikal Bridges', 'SF', 'b/bridgmi01', 33.00), ('Jalen Williams', 'SF', 'w/willija06', 36.00),
('Alperen Şengün', 'C', 's/sengual01', 38.00), ('Cade Cunningham', 'PG', 'c/cunnica01', 34.00),
('Victor Wembanyama', 'C', 'w/wembavi01', 55.00), ('CJ McCollum', 'SG', 'm/mccolcj01', 28.00),
('Jaren Jackson Jr.', 'PF', 'j/jacksja02', 35.00), ('Dejounte Murray', 'PG', 'm/murrade01', 32.00),
('Jamal Murray', 'PG', 'm/murraja01', 34.00), ('Pascal Siakam', 'PF', 's/siakapa01', 34.00),
('Brandon Ingram', 'SF', 'i/ingrabr01', 32.00), ('Anfernee Simons', 'SG', 's/simonan01', 28.00),
('Tyler Herro', 'SG', 'h/herroty01', 29.00), ('Jalen Green', 'SG', 'g/greenja05', 27.00),
('Cam Thomas', 'SG', 't/thomaca02', 25.00), ('Kyle Kuzma', 'PF', 'k/kuzmaky01', 28.00),
('RJ Barrett', 'SF', 'b/barrerj01', 26.00), ('Jerami Grant', 'PF', 'g/grantje01', 25.00),
('Miles Bridges', 'PF', 'b/bridgmi02', 28.00), ('Terry Rozier', 'PG', 'r/roziete01', 24.00),
('Fred VanVleet', 'PG', 'v/vanvlfr01', 30.00), ('Scottie Barnes', 'SF', 'b/barnesc01', 36.00),
('Franz Wagner', 'SF', 'w/wagnefr01', 32.00), ('Jordan Poole', 'SG', 'p/poolejo01', 22.00),
('D''Angelo Russell', 'PG', 'r/russeda01', 24.00), ('Evan Mobley', 'PF', 'm/mobleev01', 33.00),
('Bradley Beal', 'SG', 'b/bealbr01', 25.00), ('Klay Thompson', 'SG', 't/thompkl01', 20.00),
('Aaron Gordon', 'PF', 'g/gordoaa01', 22.00), ('Rudy Gobert', 'C', 'g/goberru01', 30.00);

INSERT INTO leagues (league_name, invite_code, max_teams, scoring_type, draft_type, creator_id) VALUES
('1. Liga: Keleti Blokk', 'EAST1', 4, 'h2h_wins', 'budget', 2), 
('2. Liga: Nyugati Part', 'WEST2', 4, 'h2h_points', 'snake', 6), 
('3. Liga: Pro Bajnokság', 'PRO03', 4, 'h2h_points', 'snake', 10); 

INSERT INTO teams (league_id, owner_id, team_name, budget, wins, losses, weekly_fantasy_points, total_fantasy_points) VALUES
(1, 2, 'Jancsika Bulls',  2000.00, 0, 0, 0.00, 0.00),
(1, 3, 'Szegedi Cápák',   2000.00, 0, 0, 0.00, 0.00),
(1, 4, 'Mamba Mentality', 2000.00, 0, 0, 0.00, 0.00),
(1, 5, 'Splash Brothers', 2000.00, 0, 0, 0.00, 0.00),
(2, 6, 'Dunk Kings',      2000.00, 0, 0, 0.00, 0.00),
(2, 7, 'Guru Ballers',    2000.00, 0, 0, 0.00, 0.00),
(2, 8, 'Parti Srácok',    2000.00, 0, 0, 0.00, 0.00),
(2, 9, 'Csak Dobálunk',   2000.00, 0, 0, 0.00, 0.00),
(3, 10, 'Tripla Dupla FC',2000.00, 0, 0, 0.00, 0.00),
(3, 11, 'Block Party',    2000.00, 0, 0, 0.00, 0.00),
(3, 12, 'Hoop Dreams',    2000.00, 0, 0, 0.00, 0.00),
(3, 13, 'Pick and Rollers',2000.00, 0, 0, 0.00, 0.00);

INSERT INTO rosters (team_id, player_id, roster_position) VALUES
(1, 1, 'PG'), (1, 2, 'SG'), (1, 3, 'SF'), (1, 4, 'PF'), (1, 5, 'C'), (1, 6, 'BENCH'), (1, 7, 'BENCH'), (1, 8, 'BENCH'), (1, 9, 'BENCH'), (1, 10, 'BENCH'),
(2, 11, 'PG'), (2, 12, 'SG'), (2, 13, 'SF'), (2, 14, 'PF'), (2, 15, 'C'), (2, 16, 'BENCH'), (2, 17, 'BENCH'), (2, 18, 'BENCH'), (2, 19, 'BENCH'), (2, 20, 'BENCH'),
(3, 21, 'PG'), (3, 22, 'SG'), (3, 23, 'SF'), (3, 24, 'PF'), (3, 25, 'C'), (3, 26, 'BENCH'), (3, 27, 'BENCH'), (3, 28, 'BENCH'), (3, 29, 'BENCH'), (3, 30, 'BENCH'),
(4, 31, 'PG'), (4, 32, 'SG'), (4, 33, 'SF'), (4, 34, 'PF'), (4, 35, 'C'), (4, 36, 'BENCH'), (4, 37, 'BENCH'), (4, 38, 'BENCH'), (4, 39, 'BENCH'), (4, 40, 'BENCH'),
(5, 1, 'PG'), (5, 2, 'SG'), (5, 3, 'SF'), (5, 4, 'PF'), (5, 5, 'C'), (5, 6, 'BENCH'), (5, 7, 'BENCH'), (5, 8, 'BENCH'), (5, 9, 'BENCH'), (5, 10, 'BENCH'),
(6, 11, 'PG'), (6, 12, 'SG'), (6, 13, 'SF'), (6, 14, 'PF'), (6, 15, 'C'), (6, 16, 'BENCH'), (6, 17, 'BENCH'), (6, 18, 'BENCH'), (6, 19, 'BENCH'), (6, 20, 'BENCH'),
(7, 21, 'PG'), (7, 22, 'SG'), (7, 23, 'SF'), (7, 24, 'PF'), (7, 25, 'C'), (7, 26, 'BENCH'), (7, 27, 'BENCH'), (7, 28, 'BENCH'), (7, 29, 'BENCH'), (7, 30, 'BENCH'),
(8, 31, 'PG'), (8, 32, 'SG'), (8, 33, 'SF'), (8, 34, 'PF'), (8, 35, 'C'), (8, 36, 'BENCH'), (8, 37, 'BENCH'), (8, 38, 'BENCH'), (8, 39, 'BENCH'), (8, 40, 'BENCH'),
(9, 1, 'PG'), (9, 2, 'SG'), (9, 3, 'SF'), (9, 4, 'PF'), (9, 5, 'C'), (9, 6, 'BENCH'), (9, 7, 'BENCH'), (9, 8, 'BENCH'), (9, 9, 'BENCH'), (9, 10, 'BENCH'),
(10, 11, 'PG'), (10, 12, 'SG'), (10, 13, 'SF'), (10, 14, 'PF'), (10, 15, 'C'), (10, 16, 'BENCH'), (10, 17, 'BENCH'), (10, 18, 'BENCH'), (10, 19, 'BENCH'), (10, 20, 'BENCH'),
(11, 21, 'PG'), (11, 22, 'SG'), (11, 23, 'SF'), (11, 24, 'PF'), (11, 25, 'C'), (11, 26, 'BENCH'), (11, 27, 'BENCH'), (11, 28, 'BENCH'), (11, 29, 'BENCH'), (11, 30, 'BENCH'),
(12, 31, 'PG'), (12, 32, 'SG'), (12, 33, 'SF'), (12, 34, 'PF'), (12, 35, 'C'), (12, 36, 'BENCH'), (12, 37, 'BENCH'), (12, 38, 'BENCH'), (12, 39, 'BENCH'), (12, 40, 'BENCH');

INSERT INTO player_daily_stats (player_id, game_date, pts, fg3m, fga, fgm, fta, ftm, reb, ast, stl, blk, tov, fantasy_points) VALUES
(1, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (2, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(3, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (4, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(5, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (6, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(7, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (8, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(9, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (10, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(11, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (12, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(13, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (14, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(15, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (16, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(17, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (18, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(19, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (20, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(21, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (22, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(23, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (24, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(25, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (26, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(27, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (28, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(29, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (30, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(31, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (32, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(33, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (34, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(35, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (36, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(37, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (38, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(39, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (40, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(41, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (42, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(43, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (44, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(45, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (46, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(47, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (48, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(49, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (50, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(51, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (52, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(53, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (54, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(55, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (56, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(57, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (58, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00),
(59, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00), (60, '2000-01-01', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.00);


INSERT INTO league_messages (league_id, author_id, content) VALUES
(1, 2, 'Üdv az 1. ligában, indul a szezon!'),
(1, 3, 'Köszi a meghívást, le foglak titeket győzni!'),
(2, 6, 'Üdv a Nyugati Part ligában srácok!'),
(2, 9, 'Hatalmas meccs volt a hétvégén!'),
(3, 10, 'Kezdő vagyok, ne kíméljetek!'),
(3, 13, 'Sok sikert mindenkinek!');
