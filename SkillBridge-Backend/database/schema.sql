-- SkillBridge Database Schema Script
-- Create database
CREATE DATABASE IF NOT EXISTS skillbridge;
USE skillbridge;

-- Skill Tests Table
CREATE TABLE IF NOT EXISTS skill_tests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    passport_id VARCHAR(50) NOT NULL,
    skill VARCHAR(100) NOT NULL,
    status VARCHAR(20) DEFAULT 'NOT_STARTED',
    score INT DEFAULT 0,
    pass_score INT DEFAULT 60,
    total_questions INT,
    correct_answers INT DEFAULT 0,
    badge_level VARCHAR(20),
    duration_minutes INT DEFAULT 0,
    start_time DATETIME,
    end_time DATETIME,
    attempts_used INT DEFAULT 0,
    max_attempts INT DEFAULT 3,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    UNIQUE KEY unique_passport_skill (passport_id, skill),
    INDEX idx_passport_id (passport_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at),
    INDEX idx_updated_at (updated_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Test Questions Table (for storing skill test questions)
CREATE TABLE IF NOT EXISTS test_questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    skill VARCHAR(100) NOT NULL,
    question_text LONGTEXT NOT NULL,
    option_a VARCHAR(255),
    option_b VARCHAR(255),
    option_c VARCHAR(255),
    option_d VARCHAR(255),
    correct_option VARCHAR(1),
    difficulty_level VARCHAR(20) DEFAULT 'MEDIUM',
    points INT DEFAULT 1,
    category VARCHAR(50),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_skill (skill),
    INDEX idx_difficulty (difficulty_level)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Test Answers Table (for tracking answers during test)
CREATE TABLE IF NOT EXISTS test_answers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    test_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    user_answer VARCHAR(1),
    is_correct BOOLEAN DEFAULT FALSE,
    time_spent_seconds INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (test_id) REFERENCES skill_tests(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES test_questions(id) ON DELETE CASCADE,
    INDEX idx_test_id (test_id),
    INDEX idx_question_id (question_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Worker Badges Table
CREATE TABLE IF NOT EXISTS worker_badges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    passport_id VARCHAR(50) NOT NULL,
    skill VARCHAR(100) NOT NULL,
    badge_level VARCHAR(20),
    earned_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    score INT,
    certification_expiry_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    UNIQUE KEY unique_badge (passport_id, skill),
    INDEX idx_passport_id (passport_id),
    INDEX idx_skill (skill),
    INDEX idx_badge_level (badge_level)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Test Statistics Table
CREATE TABLE IF NOT EXISTS test_statistics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    passport_id VARCHAR(50) NOT NULL,
    skill VARCHAR(100) NOT NULL,
    total_attempts INT DEFAULT 0,
    passed_attempts INT DEFAULT 0,
    failed_attempts INT DEFAULT 0,
    average_score DECIMAL(5,2) DEFAULT 0,
    high_score INT DEFAULT 0,
    low_score INT DEFAULT 0,
    last_attempted DATETIME,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    UNIQUE KEY unique_stats (passport_id, skill),
    INDEX idx_passport_id (passport_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert Sample Test Questions
INSERT INTO test_questions (skill, question_text, option_a, option_b, option_c, option_d, correct_option, difficulty_level, points, category) VALUES
('Plumbing', 'What is the standard size of a residential water supply line?', '1/2 inch', '3/4 inch', '1 inch', '1.5 inch', 'A', 'EASY', 1, 'Basic'),
('Plumbing', 'What does PVC stand for in plumbing?', 'Polyvinyl Chloride', 'Polyvinyl Compound', 'Plastic Vinyl Cable', 'Pressure Velocity Cylinder', 'A', 'EASY', 1, 'Basic'),
('Plumbing', 'What is the maximum slope for a drain line?', '1/4 inch per foot', '1/2 inch per foot', '1 inch per foot', '2 inches per foot', 'B', 'MEDIUM', 1, 'Installation'),
('Electrical', 'What is the standard residential voltage in most countries?', '110V', '120V', '230V', '240V', 'B', 'EASY', 1, 'Basic'),
('Electrical', 'What does a circuit breaker do?', 'Stores electrical energy', 'Protects against overload', 'Increases voltage', 'Reduces current flow', 'B', 'EASY', 1, 'Safety'),
('Carpentry', 'What is the standard size of a 2x4 lumber?', '2 inches x 4 inches', '1.5 inches x 3.5 inches', '2.5 inches x 4.5 inches', 'Varies by manufacturer', 'B', 'MEDIUM', 1, 'Materials'),
('Welding', 'What type of welding is most common in construction?', 'MIG', 'TIG', 'Stick', 'Plasma', 'C', 'MEDIUM', 1, 'Techniques'),
('HVAC', 'What does HVAC stand for?', 'Heat Ventilation Air Cooling', 'Heating Ventilation Air Conditioning', 'Heat Valve Air Circulation', 'Heating Vent Airflow Control', 'B', 'EASY', 1, 'Basics');

-- Display table creation status
SELECT CONCAT('✓ Database and tables created successfully') AS Status;
