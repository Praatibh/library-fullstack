CREATE DATABASE IF NOT EXISTS library_management;

USE library_management;

CREATE TABLE IF NOT EXISTS `ADMIN` (
  `admin_id` INT AUTO_INCREMENT PRIMARY KEY,
  `username` VARCHAR(255) NOT NULL UNIQUE,
  `password` VARCHAR(255) NOT NULL,
  `email` VARCHAR(255) NOT NULL UNIQUE,
  `created_date` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `STUDENTS` (
  `student_id` INT AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(255) NOT NULL,
  `course` VARCHAR(255) NOT NULL,
  `branch` VARCHAR(255) NOT NULL,
  `email` VARCHAR(255) NOT NULL UNIQUE,
  `password` VARCHAR(255) NOT NULL,
  `phone` VARCHAR(20) NOT NULL,
  `registration_date` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `BOOKS` (
  `book_id` INT AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(255) NOT NULL,
  `author` VARCHAR(255) NOT NULL,
  `quantity` INT NOT NULL,
  `available_copies` INT NOT NULL,
  `category` VARCHAR(255),
  `publication_date` DATE
);

CREATE TABLE IF NOT EXISTS `ISSUED_BOOKS` (
  `issue_id` INT AUTO_INCREMENT PRIMARY KEY,
  `student_id` INT NOT NULL,
  `book_id` INT NOT NULL,
  `issue_date` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `due_date` TIMESTAMP NOT NULL,
  `return_date` TIMESTAMP NULL,
  `fine_amount` DECIMAL(10, 2) DEFAULT 0.00,
  FOREIGN KEY (`student_id`) REFERENCES `STUDENTS`(`student_id`),
  FOREIGN KEY (`book_id`) REFERENCES `BOOKS`(`book_id`)
);

CREATE TABLE IF NOT EXISTS `DEFAULTERS` (
  `defaulter_id` INT AUTO_INCREMENT PRIMARY KEY,
  `student_id` INT NOT NULL,
  `book_id` INT NOT NULL,
  `dues_amount` DECIMAL(10, 2) NOT NULL,
  `status` VARCHAR(50) DEFAULT 'Pending',
  FOREIGN KEY (`student_id`) REFERENCES `STUDENTS`(`student_id`),
  FOREIGN KEY (`book_id`) REFERENCES `BOOKS`(`book_id`)
);
