-- =====================================================================
--  Java-Based Student Marks Management System - MySQL Database Script
--  Run this file in MySQL Workbench / command line (source schema.sql)
--  NOTE: Spring Boot (ddl-auto=update) can also create these tables
--        automatically; this script is for students who prefer to
--        create the database manually before the first run.
-- =====================================================================

CREATE DATABASE IF NOT EXISTS student_marks_db;
USE student_marks_db;

-- Students table (columns match the Student entity in Java)
CREATE TABLE IF NOT EXISTS students (
    id                        BIGINT AUTO_INCREMENT PRIMARY KEY,
    name                      VARCHAR(100) NOT NULL,
    email                     VARCHAR(120),
    usn                       VARCHAR(15)  NOT NULL UNIQUE,
    department                VARCHAR(80)  NOT NULL,
    semester                  INT          NOT NULL,
    phone                     VARCHAR(15),
    java_marks                INT CHECK (java_marks BETWEEN 0 AND 100),
    data_structures_marks     INT CHECK (data_structures_marks BETWEEN 0 AND 100),
    mathematics_marks         INT CHECK (mathematics_marks BETWEEN 0 AND 100),
    digital_electronics_marks INT CHECK (digital_electronics_marks BETWEEN 0 AND 100),
    computer_networks_marks   INT CHECK (computer_networks_marks BETWEEN 0 AND 100)
);

-- Admin users table (matches the User entity)
CREATE TABLE IF NOT EXISTS users (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(100) NOT NULL,
    email     VARCHAR(120),
    username  VARCHAR(50)  NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL,
    role      VARCHAR(30)  DEFAULT 'ADMIN'
);

-- Demo admin login (the Spring Boot DataLoader also creates this if missing)
INSERT IGNORE INTO users (name, email, username, password, role)
VALUES ('Administrator', 'admin@college.edu', 'admin', 'admin123', 'ADMIN');

-- Sample students for demonstration
INSERT IGNORE INTO students
    (name, email, usn, department, semester, phone, java_marks, data_structures_marks, mathematics_marks, digital_electronics_marks, computer_networks_marks)
VALUES
    ('Aarav Sharma', 'aarav@college.edu', '1MS22CS001', 'Computer Science & Engg.',      5, '9812345678', 92, 88, 95, 84, 90),
    ('Priya Nair',   'priya@college.edu', '1MS22CS002', 'Computer Science & Engg.',      5, '9812345679', 78, 82, 74, 80, 76),
    ('Ananya Iyer',  'ananya@college.edu','1MS22CS003', 'Computer Science & Engg.',      5, '9812345685', 86, 91, 83, 89, 87),
    ('Sneha Reddy',  'sneha@college.edu', '1MS22IS011', 'Information Science & Engg.',   5, '9812345680', 74, 70, 68, 72, 32),
    ('Rohan Shetty', 'rohan@college.edu', '1MS22IS012', 'Information Science & Engg.',   5, '9812345681', 45, 38, 52, 61, 49),
    ('Kabir Patel',  'kabir@college.edu', '1MS22EC021', 'Electronics & Communication',   5, '9812345683', 66, 60, 71, 64, 58),
    ('Meera Joshi',  'meera@college.edu', '1MS22CS005', 'Computer Science & Engg.',      5, '9812345682', NULL, NULL, NULL, NULL, NULL);
