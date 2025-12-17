-- Library Management System Database
-- Drop database if exists and create fresh
DROP DATABASE IF EXISTS librarydb;
CREATE DATABASE librarydb;
USE librarydb;

-- Books Table
CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    category VARCHAR(100),
    isbn VARCHAR(20) UNIQUE,
    quantity INT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Members Table
CREATE TABLE members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(255) UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Loans Table
CREATE TABLE loans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    loan_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Insert Sample Data
INSERT INTO books (title, author, category, isbn, quantity) VALUES
('Clean Code', 'Robert C. Martin', 'Programming', '978-0132350884', 5),
('Design Patterns', 'Gang of Four', 'Software Engineering', '978-0201633612', 3),
('Introduction to Algorithms', 'Cormen et al.', 'Computer Science', '978-0262033848', 4),
('The Pragmatic Programmer', 'Hunt & Thomas', 'Programming', '978-0201616224', 6),
('Head First Java', 'Kathy Sierra', 'Java', '978-0596009205', 8);

INSERT INTO members (full_name, phone, email) VALUES
('John Doe', '555-0101', 'john.doe@email.com'),
('Jane Smith', '555-0102', 'jane.smith@email.com'),
('Bob Johnson', '555-0103', 'bob.johnson@email.com'),
('Alice Williams', '555-0104', 'alice.williams@email.com');

-- Create indexes for better performance
CREATE INDEX idx_book_title ON books(title);
CREATE INDEX idx_member_name ON members(full_name);
CREATE INDEX idx_loan_status ON loans(status);
