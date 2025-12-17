-- MINIMAL DATABASE SETUP
CREATE DATABASE IF NOT EXISTS librarydb;
USE librarydb;

-- Drop existing table
DROP TABLE IF EXISTS books;

-- Simple books table
CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    quantity INT DEFAULT 1
);

-- Sample data
INSERT INTO books (title, author, quantity) VALUES
('Clean Code', 'Robert C. Martin', 5),
('Design Patterns', 'Gang of Four', 3),
('Introduction to Algorithms', 'Cormen et al.', 4),
('The Pragmatic Programmer', 'Hunt & Thomas', 6),
('Head First Java', 'Kathy Sierra', 8);
