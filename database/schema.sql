CREATE DATABASE IF NOT EXISTS gdsc_events;
USE gdsc_events;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL, -- Storing plain text for this demo (In production, use hashing!)
    role ENUM('ADMIN', 'MEMBER') DEFAULT 'MEMBER',
    status ENUM('PENDING', 'APPROVED') DEFAULT 'PENDING'
);

-- Workshops Table
CREATE TABLE IF NOT EXISTS workshops (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    speaker VARCHAR(255) NOT NULL,
    workshop_date DATETIME NOT NULL
);

-- Default Admin User (Password: admin123)
INSERT IGNORE INTO users (username, password, role, status) VALUES 
('admin', 'admin123', 'ADMIN', 'APPROVED');

INSERT IGNORE INTO workshops (title, speaker, workshop_date) VALUES 
('Intro to Cloud Study Jams', 'Alice Cloud', '2023-11-15 10:00:00'),
('Web Dev with React', 'Bob Builder', '2023-11-20 14:00:00');
