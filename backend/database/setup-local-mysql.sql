-- TownRise Centralized Services - Local MySQL Database Setup
-- Run this script to create the database for local development

-- Create database
CREATE DATABASE IF NOT EXISTS townrise_central
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE townrise_central;

-- Create user (optional - you can use root for local dev)
-- CREATE USER IF NOT EXISTS 'townrise_user'@'localhost' IDENTIFIED BY 'townrise_password';
-- GRANT ALL PRIVILEGES ON townrise_central.* TO 'townrise_user'@'localhost';
-- FLUSH PRIVILEGES;

-- Note: Tables will be created automatically by Hibernate when you run the application
-- with spring.jpa.hibernate.ddl-auto=update

-- Verify database creation
SELECT 'Database townrise_central created successfully!' AS status;

SHOW TABLES;
